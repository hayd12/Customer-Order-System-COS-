public class Customer {
    private String customerId;
    private String password;
    private String name; 
    private String address;
    private String creditCardNumber;
    private String securityQuestion;
    private String securityAnswer;
    private boolean isLoggedIn;

    /**
     * Constructs a new Customer with all required information.
     * 
     * @param customerId Unique customer identifier
     * @param password Validated password
     * @param name Customer's full name
     * @param address Customer's address
     * @param creditCardNumber 16-digit credit card number
     * @param securityQuestion Security question for two-factor authentication
     * @param securityAnswer Answer to the security question
     */
    public Customer(String customerId, String password, String name, 
                   String address, String creditCardNumber,
                   String securityQuestion, String securityAnswer) {
        this.customerId = customerId;
        this.password = password;
        this.name = name;
        this.address = address;
        this.creditCardNumber = creditCardNumber;
        this.securityQuestion = securityQuestion;
        this.securityAnswer = securityAnswer;
        this.isLoggedIn = false;  // New customers start logged out
    }

    // Getters and Setters
    public String getCustomerId() { return customerId; }
    public String getPassword() { return password; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getCreditCardNumber() { return creditCardNumber; }
    
    /**
     * Updates the customer's credit card number.
     * Used when a customer provides a new valid card during checkout.
     */
    public void setCreditCardNumber(String creditCardNumber) { 
        this.creditCardNumber = creditCardNumber; 
    }
    
    public String getSecurityQuestion() { return securityQuestion; }
    public String getSecurityAnswer() { return securityAnswer; }
    public boolean isLoggedIn() { return isLoggedIn; }
    public void setLoggedIn(boolean loggedIn) { isLoggedIn = loggedIn; }
}
