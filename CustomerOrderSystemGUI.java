import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 * GUI Application for the Customer Order System.
 * Provides a graphical interface for all system use cases including
 * account creation, login, shopping, and order management.
 */
public class CustomerOrderSystemGUI extends JFrame {
    private CustomerOrderSystem system;
    private JPanel mainPanel;
    private CardLayout cardLayout;
    
    // Panel names for CardLayout
    private static final String LOGIN_PANEL = "Login";
    private static final String REGISTER_PANEL = "Register";
    private static final String MAIN_MENU_PANEL = "MainMenu";
    private static final String CATALOG_PANEL = "Catalog";
    private static final String CART_PANEL = "Cart";
    private static final String CHECKOUT_PANEL = "Checkout";
    private static final String ORDERS_PANEL = "Orders";
    
    // UI Components
    private JTextField loginIdField;
    private JPasswordField loginPasswordField;
    private JTextField loginSecurityAnswerField;
    
    private DefaultTableModel catalogTableModel;
    private DefaultTableModel cartTableModel;
    private DefaultTableModel ordersTableModel;
    
    private JLabel welcomeLabel;
    private JLabel cartTotalLabel;
    
    /**
     * Constructs the GUI application and initializes all components.
     */
    public CustomerOrderSystemGUI() {
        system = new CustomerOrderSystem();
        
        // Create demo account for testing
        system.createAccount("demo", "Demo@123", "Demo User",
            "123 Demo Street", "1234567890123456",
            system.getAvailableSecurityQuestions()[0], "TestAnswer");
        
        setTitle("Customer Order System");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        createLoginPanel();
        createRegisterPanel();
        createMainMenuPanel();
        createCatalogPanel();
        createCartPanel();
        createCheckoutPanel();
        createOrdersPanel();
        
        add(mainPanel);
        cardLayout.show(mainPanel, LOGIN_PANEL);
        
        setVisible(true);
    }
    
    /**
     * Creates the login panel with ID, password, and security answer fields.
     */
    private void createLoginPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title
        JLabel titleLabel = new JLabel("Customer Order System - Login", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Customer ID:"), gbc);
        
        gbc.gridx = 1;
        loginIdField = new JTextField(20);
        formPanel.add(loginIdField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Password:"), gbc);
        
        gbc.gridx = 1;
        loginPasswordField = new JPasswordField(20);
        formPanel.add(loginPasswordField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Security Answer:"), gbc);
        
        gbc.gridx = 1;
        loginSecurityAnswerField = new JTextField(20);
        formPanel.add(loginSecurityAnswerField, gbc);
        
        panel.add(formPanel, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton loginButton = new JButton("Login");
        loginButton.addActionListener(e -> performLogin());
        
        JButton registerButton = new JButton("Create Account");
        registerButton.addActionListener(e -> cardLayout.show(mainPanel, REGISTER_PANEL));
        
        JButton exitButton = new JButton("Exit");
        exitButton.addActionListener(e -> System.exit(0));
        
        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);
        buttonPanel.add(exitButton);
        
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        mainPanel.add(panel, LOGIN_PANEL);
    }
    
    /**
     * Creates the registration panel for new account creation.
     */
    private void createRegisterPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title
        JLabel titleLabel = new JLabel("Create New Account", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JTextField regIdField = new JTextField(20);
        JPasswordField regPasswordField = new JPasswordField(20);
        JTextField regNameField = new JTextField(20);
        JTextField regAddressField = new JTextField(20);
        JTextField regCardField = new JTextField(20);
        JComboBox<String> securityQuestionBox = new JComboBox<>(system.getAvailableSecurityQuestions());
        JTextField regSecurityAnswerField = new JTextField(20);
        
        int row = 0;
        
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Customer ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(regIdField, gbc);
        
        row++;
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        formPanel.add(regPasswordField, gbc);
        
        row++;
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Full Name:"), gbc);
        gbc.gridx = 1;
        formPanel.add(regNameField, gbc);
        
        row++;
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Address:"), gbc);
        gbc.gridx = 1;
        formPanel.add(regAddressField, gbc);
        
        row++;
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Credit Card (16 digits):"), gbc);
        gbc.gridx = 1;
        formPanel.add(regCardField, gbc);
        
        row++;
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Security Question:"), gbc);
        gbc.gridx = 1;
        formPanel.add(securityQuestionBox, gbc);
        
        row++;
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Security Answer:"), gbc);
        gbc.gridx = 1;
        formPanel.add(regSecurityAnswerField, gbc);
        
        panel.add(formPanel, BorderLayout.CENTER);
        
        // Info panel
        JTextArea infoArea = new JTextArea(
            "Password Requirements:\n" +
            "- At least 6 characters\n" +
            "- At least 1 digit\n" +
            "- At least 1 uppercase letter\n" +
            "- At least 1 special character (@#$%&*)"
        );
        infoArea.setEditable(false);
        infoArea.setBackground(panel.getBackground());
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.add(infoArea, BorderLayout.CENTER);
        panel.add(infoPanel, BorderLayout.EAST);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton createButton = new JButton("Create Account");
        createButton.addActionListener(e -> {
            String result = system.createAccount(
                regIdField.getText().trim(),
                new String(regPasswordField.getPassword()),
                regNameField.getText().trim(),
                regAddressField.getText().trim(),
                regCardField.getText().trim(),
                (String) securityQuestionBox.getSelectedItem(),
                regSecurityAnswerField.getText().trim()
            );
            
            if (result.startsWith("SUCCESS")) {
                JOptionPane.showMessageDialog(this, result, "Success", JOptionPane.INFORMATION_MESSAGE);
                cardLayout.show(mainPanel, LOGIN_PANEL);
            } else {
                JOptionPane.showMessageDialog(this, result, "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        JButton backButton = new JButton("Back to Login");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, LOGIN_PANEL));
        
        buttonPanel.add(createButton);
        buttonPanel.add(backButton);
        
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        mainPanel.add(panel, REGISTER_PANEL);
    }
    
    /**
     * Creates the main menu panel after successful login.
     */
    private void createMainMenuPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        welcomeLabel = new JLabel("Welcome!", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(welcomeLabel, BorderLayout.NORTH);
        
        JPanel menuPanel = new JPanel(new GridLayout(5, 1, 10, 10));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(50, 150, 50, 150));
        
        JButton catalogButton = createMenuButton("Browse Products", CATALOG_PANEL);
        JButton cartButton = createMenuButton("View Shopping Cart", CART_PANEL);
        JButton ordersButton = createMenuButton("View My Orders", ORDERS_PANEL);
        JButton logoutButton = new JButton("Log Out");
        logoutButton.setFont(new Font("Arial", Font.PLAIN, 16));
        logoutButton.addActionListener(e -> performLogout());
        
        menuPanel.add(catalogButton);
        menuPanel.add(cartButton);
        menuPanel.add(ordersButton);
        menuPanel.add(logoutButton);
        
        panel.add(menuPanel, BorderLayout.CENTER);
        
        mainPanel.add(panel, MAIN_MENU_PANEL);
    }
    
    /**
     * Creates the product catalog panel with product table.
     */
    private void createCatalogPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Product Catalog", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Product table
        String[] columnNames = {"Product ID", "Name", "Description", "Regular Price", "Sale Price"};
        catalogTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable catalogTable = new JTable(catalogTableModel);
        catalogTable.getSelectionModel().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(catalogTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Bottom panel with add to cart functionality
        JPanel bottomPanel = new JPanel(new FlowLayout());
        
        JLabel qtyLabel = new JLabel("Quantity:");
        JSpinner quantitySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        
        JButton addToCartButton = new JButton("Add to Cart");
        addToCartButton.addActionListener(e -> {
            int selectedRow = catalogTable.getSelectedRow();
            if (selectedRow >= 0) {
                String productId = (String) catalogTableModel.getValueAt(selectedRow, 0);
                int quantity = (Integer) quantitySpinner.getValue();
                String result = system.selectItems(productId, quantity);
                
                if (result.startsWith("SUCCESS")) {
                    JOptionPane.showMessageDialog(this, result, "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, result, "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select a product first.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        JButton viewCartButton = new JButton("View Cart");
        viewCartButton.addActionListener(e -> {
            updateCartPanel();
            cardLayout.show(mainPanel, CART_PANEL);
        });
        
        JButton backButton = new JButton("Back to Menu");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, MAIN_MENU_PANEL));
        
        bottomPanel.add(qtyLabel);
        bottomPanel.add(quantitySpinner);
        bottomPanel.add(addToCartButton);
        bottomPanel.add(viewCartButton);
        bottomPanel.add(backButton);
        
        panel.add(bottomPanel, BorderLayout.SOUTH);
        
        mainPanel.add(panel, CATALOG_PANEL);
    }
    
    /**
     * Creates the shopping cart panel.
     */
    private void createCartPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Shopping Cart", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Cart table
        String[] columnNames = {"Product", "Quantity", "Unit Price", "Subtotal"};
        cartTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable cartTable = new JTable(cartTableModel);
        JScrollPane scrollPane = new JScrollPane(cartTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Total panel
        JPanel totalPanel = new JPanel(new GridLayout(4, 1));
        cartTotalLabel = new JLabel("Subtotal: $0.00");
        JLabel taxLabel = new JLabel("Tax (8%): $0.00");
        JLabel grandTotalLabel = new JLabel("Total: $0.00");
        
        totalPanel.add(cartTotalLabel);
        totalPanel.add(taxLabel);
        totalPanel.add(grandTotalLabel);
        
        panel.add(totalPanel, BorderLayout.EAST);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton checkoutButton = new JButton("Proceed to Checkout");
        checkoutButton.addActionListener(e -> {
            if (system.getCurrentCustomer() != null) {
                cardLayout.show(mainPanel, CHECKOUT_PANEL);
            } else {
                JOptionPane.showMessageDialog(this, "Please login first.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        JButton continueShoppingButton = new JButton("Continue Shopping");
        continueShoppingButton.addActionListener(e -> cardLayout.show(mainPanel, CATALOG_PANEL));
        
        JButton backButton = new JButton("Back to Menu");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, MAIN_MENU_PANEL));
        
        buttonPanel.add(checkoutButton);
        buttonPanel.add(continueShoppingButton);
        buttonPanel.add(backButton);
        
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        mainPanel.add(panel, CART_PANEL);
    }
    
    /**
     * Creates the checkout panel for order placement.
     */
    private void createCheckoutPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Checkout", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Delivery Method:"), gbc);
        
        gbc.gridx = 1;
        JComboBox<String> deliveryBox = new JComboBox<>(new String[]{"MAIL ($3.00)", "PICKUP (Free)"});
        formPanel.add(deliveryBox, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Credit Card:"), gbc);
        
        gbc.gridx = 1;
        JTextField cardField = new JTextField(20);
        formPanel.add(cardField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        JCheckBox useStoredCardBox = new JCheckBox("Use stored credit card");
        useStoredCardBox.addActionListener(e -> {
            cardField.setEnabled(!useStoredCardBox.isSelected());
            if (useStoredCardBox.isSelected()) {
                cardField.setText("");
            }
        });
        formPanel.add(useStoredCardBox, gbc);
        
        panel.add(formPanel, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton placeOrderButton = new JButton("Place Order");
        placeOrderButton.addActionListener(e -> {
            String deliveryMethod = deliveryBox.getSelectedIndex() == 0 ? "MAIL" : "PICKUP";
            String creditCard = useStoredCardBox.isSelected() ? null : cardField.getText().trim();
            
            String result = system.makeOrder(deliveryMethod, creditCard);
            
            if (result.startsWith("SUCCESS")) {
                JOptionPane.showMessageDialog(this, result, "Success", JOptionPane.INFORMATION_MESSAGE);
                updateCartPanel();
                cardLayout.show(mainPanel, MAIN_MENU_PANEL);
            } else {
                JOptionPane.showMessageDialog(this, result, "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> cardLayout.show(mainPanel, CART_PANEL));
        
        buttonPanel.add(placeOrderButton);
        buttonPanel.add(cancelButton);
        
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        mainPanel.add(panel, CHECKOUT_PANEL);
    }
    
    /**
     * Creates the orders panel to display order history.
     */
    private void createOrdersPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("My Orders", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Orders display area
        JTextArea ordersArea = new JTextArea();
        ordersArea.setEditable(false);
        ordersArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(ordersArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> {
            String orderText = system.viewOrders();
            ordersArea.setText(orderText);
        });
        
        JButton backButton = new JButton("Back to Menu");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, MAIN_MENU_PANEL));
        
        buttonPanel.add(refreshButton);
        buttonPanel.add(backButton);
        
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        mainPanel.add(panel, ORDERS_PANEL);
    }
    
    /**
     * Performs login authentication.
     */
    private void performLogin() {
        String customerId = loginIdField.getText().trim();
        String password = new String(loginPasswordField.getPassword());
        String securityAnswer = loginSecurityAnswerField.getText().trim();
        
        String result = system.logOn(customerId, password, securityAnswer);
        
        if (result.startsWith("SUCCESS")) {
            welcomeLabel.setText("Welcome, " + system.getCurrentCustomer().getName() + "!");
            loadProductCatalog();
            cardLayout.show(mainPanel, MAIN_MENU_PANEL);
            
            // Clear login fields
            loginIdField.setText("");
            loginPasswordField.setText("");
            loginSecurityAnswerField.setText("");
        } else {
            JOptionPane.showMessageDialog(this, result, "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Performs logout operation.
     */
    private void performLogout() {
        String result = system.logOut();
        JOptionPane.showMessageDialog(this, result, "Logout", JOptionPane.INFORMATION_MESSAGE);
        cardLayout.show(mainPanel, LOGIN_PANEL);
    }
    
    /**
     * Loads product catalog into the table.
     */
    private void loadProductCatalog() {
        catalogTableModel.setRowCount(0);
        List<Product> products = system.getProductCatalog();
        
        for (Product p : products) {
            catalogTableModel.addRow(new Object[]{
                p.getProductId(),
                p.getName(),
                p.getDescription(),
                String.format("$%.2f", p.getRegularPrice()),
                String.format("$%.2f", p.getSalesPrice())
            });
        }
    }
    
    /**
     * Updates the cart panel with current cart contents.
     */
    private void updateCartPanel() {
        cartTableModel.setRowCount(0);
        
        Cart cart = system.getCurrentCart();
        
        if (cart.isEmpty()) {
            cartTotalLabel.setText("Subtotal: $0.00");
            return;
        }
        
        // Add each cart item to the table
        for (CartItem item : cart.getItems()) {
            cartTableModel.addRow(new Object[]{
                item.getProduct().getName(),
                item.getQuantity(),
                String.format("$%.2f", item.getProduct().getSalesPrice()),
                String.format("$%.2f", item.getSubtotal())
            });
        }
        
        // Update the totals
        cartTotalLabel.setText(String.format("Subtotal: $%.2f", cart.getSubtotal()));
        // You'll also want to update the tax and grand total labels if you have references to them
    }
    
    /**
     * Creates a menu button with consistent styling.
     */
    private JButton createMenuButton(String text, String panelName) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.PLAIN, 16));
        button.addActionListener(e -> {
            if (panelName.equals(CATALOG_PANEL)) {
                loadProductCatalog();
            }
            cardLayout.show(mainPanel, panelName);
        });
        return button;
    }
    
    /**
     * Main method to launch the GUI application.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CustomerOrderSystemGUI());
    }
}