import java.util.*;

/**
 * Main system class implementing all Customer Order System use cases.
 * Manages customers, products, orders, and shopping cart functionality.
 * Includes interactive console application for demonstrating all features.
 */
public class CustomerOrderSystem {
    private Map<String, Customer> customers;
    private Map<String, Product> products;
    private List<Order> orders;
    private Customer currentCustomer;
    private Cart currentCart;
    private int loginAttempts;
    private BankService bankService;
    private int orderCounter;

    private static final String[] SECURITY_QUESTIONS = {
        "What is your mother's maiden name?",
        "What was the name of your first pet?",
        "What city were you born in?",
        "What is your favorite book?",
        "What was your childhood nickname?"
    };

    /**
     * Constructs a new Customer Order System and initializes the product catalog.
     */
    public CustomerOrderSystem() {
        customers = new HashMap<>();
        products = new HashMap<>();
        orders = new ArrayList<>();
        currentCart = new Cart();
        bankService = new BankService();
        loginAttempts = 0;
        orderCounter = 1;
        initializeProducts();
    }

    /**
     * Initializes the product catalog with sample products.
     */
    private void initializeProducts() {
        products.put("P001", new Product("P001", "Laptop",
            "High-performance laptop", 1200.00, 999.99));
        products.put("P002", new Product("P002", "Mouse",
            "Wireless mouse", 50.00, 39.99));
        products.put("P003", new Product("P003", "Keyboard",
            "Mechanical keyboard", 150.00, 129.99));
        products.put("P004", new Product("P004", "Monitor",
            "27-inch 4K monitor", 500.00, 449.99));
        products.put("P005", new Product("P005", "Headphones",
            "Noise-cancelling headphones", 300.00, 249.99));
    }

    /**
     * USE CASE: Create Account
     * Creates a new customer account with validated credentials.
     */
    public String createAccount(String customerId, String password, String name,
                               String address, String creditCardNumber,
                               String securityQuestion, String securityAnswer) {
        if (customers.containsKey(customerId)) {
            return "ERROR: Customer ID already exists. Please choose a different ID.";
        }

        if (!validateCustomerId(customerId)) {
            return "ERROR: Invalid customer ID format.";
        }

        if (!validatePassword(password)) {
            return "ERROR: Password must have at least 6 characters, including " +
                   "one digit, one special character (@#$%&*), and one uppercase letter.";
        }

        if (name == null || name.trim().isEmpty() ||
            address == null || address.trim().isEmpty() ||
            creditCardNumber == null || creditCardNumber.trim().isEmpty()) {
            return "ERROR: Name, address, and credit card number cannot be empty.";
        }

        if (!creditCardNumber.matches("\\d{16}")) {
            return "ERROR: Credit card number must be 16 digits.";
        }

        Customer customer = new Customer(customerId, password, name, address,
                                        creditCardNumber, securityQuestion, securityAnswer);
        customers.put(customerId, customer);

        return "SUCCESS: Account created successfully!";
    }

    /**
     * USE CASE: Log On
     * Authenticates a customer using ID, password, and security question.
     */
    public String logOn(String customerId, String password, String securityAnswer) {
        Customer customer = customers.get(customerId);

        if (customer == null) {
            return "ERROR: No account found with this ID.";
        }

        if (!customer.getPassword().equals(password)) {
            loginAttempts++;

            if (loginAttempts >= 3) {
                loginAttempts = 0;
                return "ERROR: Maximum login attempts exceeded. Access denied.";
            }

            return "ERROR: Incorrect password. Attempt " + loginAttempts + " of 3.";
        }

        loginAttempts = 0;

        if (!customer.getSecurityAnswer().equalsIgnoreCase(securityAnswer)) {
            return "ERROR: Incorrect security answer.";
        }

        customer.setLoggedIn(true);
        currentCustomer = customer;
        return "SUCCESS: Welcome, " + customer.getName() + "!";
    }

    /**
     * USE CASE: Log Out
     * Logs out the currently logged-in customer.
     */
    public String logOut() {
        if (currentCustomer == null || !currentCustomer.isLoggedIn()) {
            return "ERROR: No customer is currently logged in.";
        }

        currentCustomer.setLoggedIn(false);
        String name = currentCustomer.getName();
        currentCustomer = null;
        currentCart.clear();

        return "SUCCESS: " + name + " has been logged out.";
    }

    /**
     * USE CASE: Select Items (Part 1)
     * Returns the product catalog for browsing.
     */
    public List<Product> getProductCatalog() {
        return new ArrayList<>(products.values());
    }

    /**
     * USE CASE: Select Items (Part 2)
     * Adds selected products and quantities to the shopping cart.
     */
    public String selectItems(String productId, int quantity) {
        Product product = products.get(productId);
        if (product == null) {
            return "ERROR: Product not found.";
        }

        if (quantity <= 0) {
            return "ERROR: Quantity must be positive.";
        }

        currentCart.addItem(product, quantity);

        return "SUCCESS: Added " + quantity + " x " + product.getName() + " to cart.";
    }

    /**
     * Displays the current shopping cart contents with prices and totals.
     */
    public String viewCart() {
        if (currentCart.isEmpty()) {
            return "Cart is empty.";
        }

        StringBuilder sb = new StringBuilder("=== Shopping Cart ===\n");
        for (CartItem item : currentCart.getItems()) {
            sb.append(String.format("%s - Qty: %d - $%.2f\n",
                item.getProduct().getName(),
                item.getQuantity(),
                item.getSubtotal()));
        }
        sb.append(String.format("\nSubtotal: $%.2f\n", currentCart.getSubtotal()));
        sb.append(String.format("Tax (8%%): $%.2f\n", currentCart.getTax()));
        sb.append(String.format("Total: $%.2f\n", currentCart.getTotal()));

        return sb.toString();
    }

    /**
     * USE CASE: Make Order
     * Places an order for the items in the shopping cart.
     */
    public String makeOrder(String deliveryMethod, String creditCardNumber) {
        if (currentCustomer == null || !currentCustomer.isLoggedIn()) {
            return "ERROR: You must be logged in to place an order.";
        }

        if (currentCart.isEmpty()) {
            return "ERROR: Your cart is empty.";
        }

        double deliveryFee = 0.0;
        String method = "";

        if ("MAIL".equalsIgnoreCase(deliveryMethod)) {
            deliveryFee = 3.00;
            method = "Mail Delivery";
        } else if ("PICKUP".equalsIgnoreCase(deliveryMethod)) {
            deliveryFee = 0.00;
            method = "In-Store Pickup";
        } else {
            return "ERROR: Invalid delivery method. Choose MAIL or PICKUP.";
        }

        double total = currentCart.getTotal() + deliveryFee;

        String cardToUse = (creditCardNumber != null && !creditCardNumber.isEmpty())
                          ? creditCardNumber
                          : currentCustomer.getCreditCardNumber();

        String authNumber = bankService.chargeCard(cardToUse, total);

        if (authNumber == null) {
            return "ERROR: Payment declined. Please check your credit card information.";
        }

        if (creditCardNumber != null && !creditCardNumber.isEmpty() &&
            !creditCardNumber.equals(currentCustomer.getCreditCardNumber())) {
            currentCustomer.setCreditCardNumber(creditCardNumber);
        }

        String orderId = "ORD" + String.format("%05d", orderCounter++);
        Order order = new Order(orderId, currentCustomer.getCustomerId(),
                               currentCart.getItems(), method, deliveryFee,
                               total, authNumber);
        orders.add(order);

        currentCart.clear();

        return String.format("SUCCESS: Order placed successfully!\n" +
                           "Order ID: %s\n" +
                           "Delivery: %s\n" +
                           "Total: $%.2f\n" +
                           "Authorization: %s",
                           orderId, method, total, authNumber);
    }

    /**
     * USE CASE: View Order
     * Displays all orders for the currently logged-in customer.
     */
    public String viewOrders() {
        if (currentCustomer == null || !currentCustomer.isLoggedIn()) {
            return "ERROR: You must be logged in to view orders.";
        }

        List<Order> customerOrders = new ArrayList<>();
        for (Order order : orders) {
            if (order.getCustomerId().equals(currentCustomer.getCustomerId())) {
                customerOrders.add(order);
            }
        }

        if (customerOrders.isEmpty()) {
            return "You have no orders.";
        }

        StringBuilder sb = new StringBuilder("=== Your Orders ===\n\n");
        for (Order order : customerOrders) {
            sb.append(String.format("Order ID: %s\n", order.getOrderId()));
            sb.append(String.format("Date: %s\n", order.getOrderDate()));
            sb.append("Items:\n");

            for (CartItem item : order.getItems()) {
                sb.append(String.format("  - %s x%d: $%.2f\n",
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.getSubtotal()));
            }

            sb.append(String.format("Delivery: %s ($%.2f)\n",
                order.getDeliveryMethod(), order.getDeliveryFee()));
            sb.append(String.format("Total: $%.2f\n", order.getTotal()));
            sb.append(String.format("Auth: %s\n\n", order.getAuthorizationNumber()));
        }

        return sb.toString();
    }

    // ========== Helper Methods ==========

    private boolean validateCustomerId(String customerId) {
        return customerId != null && !customerId.trim().isEmpty();
    }

    private boolean validatePassword(String password) {
        if (password == null || password.length() < 6) {
            return false;
        }

        boolean hasDigit = false;
        boolean hasUpper = false;
        boolean hasSpecial = false;
        String specialChars = "@#$%&*";

        for (char c : password.toCharArray()) {
            if (Character.isDigit(c)) hasDigit = true;
            if (Character.isUpperCase(c)) hasUpper = true;
            if (specialChars.indexOf(c) >= 0) hasSpecial = true;
        }

        return hasDigit && hasUpper && hasSpecial;
    }

    /**
     * Retrieves the security question for a given customer ID.
     */
    public String getSecurityQuestion(String customerId) {
        Customer customer = customers.get(customerId);
        return (customer != null) ? customer.getSecurityQuestion() : null;
    }

    /**
     * Returns the list of available security questions for account creation.
     */
    public String[] getAvailableSecurityQuestions() {
        return SECURITY_QUESTIONS.clone();
    }

    /**
     * Returns the currently logged-in customer.
     */
    public Customer getCurrentCustomer() {
        return currentCustomer;
    }
    
    /**
     * Returns the current shopping cart.
     * 
     * @return Current cart instance
     */
    public Cart getCurrentCart() {
        return currentCart;
    }

    // ========== Interactive Console Application ==========

    /**
     * Main interactive console application demonstrating all use cases.
     * Provides menu-driven interface for users to navigate through system features.
     */
    public static void main(String[] args) {
        CustomerOrderSystem cos = new CustomerOrderSystem();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("\n");
        System.out.println("CUSTOMER ORDER SYSTEM - INTERACTIVE DEMO");
        System.out.println("\n");

        // Pre-populate with demo account for testing
        System.out.println("Setting up demo account...\n");
        cos.createAccount("john123", "Pass@123", "John Doe",
            "123 Main St", "1234567890123456",
            cos.getAvailableSecurityQuestions()[0], "Smith");

        while (running) {
            System.out.println("\nMAIN MENU");
            System.out.println("1. Create Account");
            System.out.println("2. Log In");
            System.out.println("3. View Catalog");
            System.out.println("4. Add to Cart");
            System.out.println("5. View Cart");
            System.out.println("6. Place Order");
            System.out.println("7. View Orders");
            System.out.println("8. Log Out");
            System.out.println("9. Exit");
            System.out.println("");

            System.out.print("Enter choice (1-9): ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    createAccountMenu(cos, scanner);
                    break;
                case "2":
                    loginMenu(cos, scanner);
                    break;
                case "3":
                    viewCatalog(cos);
                    break;
                case "4":
                    addToCartMenu(cos, scanner);
                    break;
                case "5":
                    System.out.println("\n" + cos.viewCart());
                    break;
                case "6":
                    makeOrderMenu(cos, scanner);
                    break;
                case "7":
                    System.out.println("\n" + cos.viewOrders());
                    break;
                case "8":
                    System.out.println("\n" + cos.logOut());
                    break;
                case "9":
                    System.out.println("\nThank you for using Customer Order System!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    private static void createAccountMenu(CustomerOrderSystem cos, Scanner scanner) {
        System.out.println("\n=== CREATE ACCOUNT ===");

        System.out.print("Enter Customer ID: ");
        String customerId = scanner.nextLine().trim();

        System.out.print("Enter Password (min 6 chars, 1 digit, 1 uppercase, 1 special char @#$%&*): ");
        String password = scanner.nextLine();

        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Address: ");
        String address = scanner.nextLine().trim();

        System.out.print("Enter 16-digit Credit Card: ");
        String creditCard = scanner.nextLine().trim();

        String[] questions = cos.getAvailableSecurityQuestions();
        System.out.println("Select Security Question:");
        for (int i = 0; i < questions.length; i++) {
            System.out.println((i + 1) + ". " + questions[i]);
        }
        System.out.print("Enter choice (1-5): ");
        int qChoice = Integer.parseInt(scanner.nextLine()) - 1;
        String question = questions[Math.max(0, Math.min(qChoice, 4))];

        System.out.print("Enter answer to security question: ");
        String answer = scanner.nextLine().trim();

        String result = cos.createAccount(customerId, password, name, address,
                                         creditCard, question, answer);
        System.out.println("\n" + result);
    }

    private static void loginMenu(CustomerOrderSystem cos, Scanner scanner) {
        System.out.println("\n=== LOG IN ===");

        System.out.print("Enter Customer ID: ");
        String customerId = scanner.nextLine().trim();

        String question = cos.getSecurityQuestion(customerId);
        if (question != null) {
            System.out.println("Security Question: " + question);
        }

        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        System.out.print("Enter Security Answer: ");
        String answer = scanner.nextLine().trim();

        String result = cos.logOn(customerId, password, answer);
        System.out.println("\n" + result);
    }

    private static void viewCatalog(CustomerOrderSystem cos) {
        System.out.println("\n=== PRODUCT CATALOG ===");
        List<Product> catalog = cos.getProductCatalog();
        for (Product p : catalog) {
            System.out.printf("%-5s %-15s $%-8.2f (was $%.2f)\n",
                p.getProductId(), p.getName(), p.getSalesPrice(), p.getRegularPrice());
        }
    }

    private static void addToCartMenu(CustomerOrderSystem cos, Scanner scanner) {
        System.out.println("\n=== ADD TO CART ===");

        System.out.print("Enter Product ID: ");
        String productId = scanner.nextLine().trim();

        System.out.print("Enter Quantity: ");
        try {
            int quantity = Integer.parseInt(scanner.nextLine().trim());
            String result = cos.selectItems(productId, quantity);
            System.out.println("\n" + result);
        } catch (NumberFormatException e) {
            System.out.println("\nERROR: Invalid quantity format.");
        }
    }

    private static void makeOrderMenu(CustomerOrderSystem cos, Scanner scanner) {
        System.out.println("\n=== PLACE ORDER ===");

        System.out.println("Delivery Options:");
        System.out.println("1. MAIL ($3.00)");
        System.out.println("2. PICKUP (Free)");
        System.out.print("Enter choice (1-2): ");
        String deliveryChoice = scanner.nextLine().trim();

        String delivery = deliveryChoice.equals("1") ? "MAIL" : "PICKUP";

        System.out.print("Use stored credit card? (Y/N): ");
        String useStored = scanner.nextLine().trim().toUpperCase();

        String cardNumber = null;
        if (useStored.equals("N")) {
            System.out.print("Enter 16-digit Credit Card: ");
            cardNumber = scanner.nextLine().trim();
        }

        String result = cos.makeOrder(delivery, cardNumber);
        System.out.println("\n" + result);
    }
}