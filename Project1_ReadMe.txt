PROJECT OVERVIEW
The Customer Order System is a Java-based e-commerce platform that demonstrates core OOP principles
through a complete shopping and order management system. Part 3 includes a fully functional console
application and a GUI application that demonstrate all use cases.

HOW TO RUN THE PROGRAM

COMPILATION:
1. Open your terminal/command prompt in the project directory
2. Compile all Java files:
   javac *.java

3. Run the console program:
   java CustomerOrderSystem

4. Run the GUI program:
   java CustomerOrderSystemGUI

PROGRAM FEATURES

USE CASES DEMONSTRATED:
1. Create Account - Register new customers with validation
   - Customer ID and password validation
   - Credit card verification
   - Security question setup for authentication

2. Log On - Authenticate customers with security features
   - ID/password validation with 3-attempt limit
   - Security question verification
   - Session management

3. Select Items - Browse and add products to cart
   - View complete product catalog with prices
   - Add multiple items with quantities
   - Automatic duplicate handling (quantity updates)

4. View Cart - Display shopping cart contents
   - Item details with quantities and subtotals
   - Automatic tax calculation (8%)
   - Running total display

5. Make Order - Process purchases with payment
   - Delivery method selection (Mail or Pickup)
   - Credit card processing via BankService
   - Order confirmation with authorization number

6. View Orders - Review order history
   - Display all customer orders with details
   - Item breakdown per order
   - Delivery and payment information

7. Log Out - Secure session termination
   - Clear shopping cart on logout
   - Reset session state

CLASS STRUCTURE & UPDATES FROM PART 2

NO MAJOR STRUCTURAL CHANGES - The UML design from previous parts has been maintained.
The following enhancements were made for Part 3:

1. CustomerOrderSystemGUI.java
   - Added complete GUI application using Java Swing
   - Implemented CardLayout for smooth screen transitions
   - Created login, registration, main menu, catalog, cart, checkout, and orders screens
   - Added table displays for products and cart items
   - Implemented form validation with dialog messages
   - Added real-time cart total calculations in GUI

2. Enhanced User Experience
   - Modern graphical interface with intuitive navigation
   - Button-based menu system for easy access
   - Table-based product and cart displays
   - Dropdown menus for selections
   - Spinner controls for quantity input
   - Success and error dialogs for user feedback

3. Code Quality
   - Consistent naming conventions maintained
   - Proper encapsulation in GUI components
   - Event-driven programming for user interactions
   - Separation of GUI logic and business logic

VALIDATION & ERROR HANDLING

Password Validation:
- Minimum 6 characters
- At least 1 digit
- At least 1 uppercase letter
- At least 1 special character (@#$%&*)

Credit Card Validation:
- Exactly 16 digits
- Numeric format validation

Customer ID Validation:
- Non-empty string

Login Security:
- Maximum 3 failed attempts before lockout
- Security question verification required
- Automatic login attempt counter reset

Delivery Method Validation:
- Only "MAIL" or "PICKUP" accepted
- Proper fee calculation ($3 for mail, free for pickup)

SAMPLE EXECUTION FLOW

Console Application:
1. System creates a new CustomerOrderSystem
2. System initializes with 5 sample products:
   - P001: Laptop ($999.99)
   - P002: Mouse ($39.99)
   - P003: Keyboard ($129.99)
   - P004: Monitor ($449.99)
   - P005: Headphones ($249.99)

3. User can create account: john123 with password Pass@123
4. User logs in with security answer verification
5. User browses product catalog
6. User adds items to cart (automatically accumulates quantities)
7. User views cart with subtotal, tax (8%), and total
8. User places order with mail delivery ($3 fee)
9. System processes payment and displays order confirmation
10. User views all orders including the new one
11. User logs out

GUI Application:
1. System launches with login screen
2. User can login with demo account (demo / Demo@123) or create new account
3. After login, main menu displays with welcome message
4. User clicks "Browse Products" to view catalog in table format
5. User selects product from table, adjusts quantity with spinner
6. User clicks "Add to Cart" and receives confirmation dialog
7. User clicks "View Cart" to see all items with calculated totals
8. User clicks "Proceed to Checkout" and selects delivery method
9. User chooses to use stored card or enters new card
10. User clicks "Place Order" and receives order confirmation
11. User clicks "View My Orders" to see complete order history
12. User clicks "Log Out" to end session

TESTING SCENARIOS

Test 1: Successful Account Creation & Order
- Create account with valid credentials
- Log in successfully
- Add items and make order
- Verify order appears in order history

Test 2: Password Validation
- Try password without digit (FAILS)
- Try password without uppercase (FAILS)
- Try password without special char (FAILS)
- Try valid password (SUCCEEDS)

Test 3: Login Security
- Enter wrong password 3 times
- Verify lockout message appears
- Create new session and try again

Test 4: Cart Management
- Add same product twice with different quantities
- Verify quantities accumulate
- View cart and verify totals
- Clear cart on logout

Test 5: Payment Processing
- Use valid 16-digit card
- Verify 90% approval rate (simulated by BankService)
- Check order confirmation
- Verify authorization number generated

Test 6: GUI Navigation
- Test all screen transitions using buttons
- Verify tables display data correctly
- Test form validation with invalid inputs
- Verify dialogs appear for errors and confirmations

Test 7: GUI Cart Operations
- Add items using table selection and spinner
- Verify cart totals update correctly
- Test checkout with different delivery methods
- Verify "Use stored card" checkbox functionality

FILE STRUCTURE
Product.java                  - Product catalog item definition
CartItem.java                 - Shopping cart line item
Cart.java                     - Shopping cart container
Customer.java                 - Customer account information
Order.java                    - Completed order record
BankService.java              - Payment processing service
CustomerOrderSystem.java      - Main system class with console application
CustomerOrderSystemGUI.java   - GUI application with Swing interface

DEMO ACCOUNTS

Console Application:
Customer ID: john123
Password: Pass@123
Security Question: What is your mother's maiden name?
Security Answer: Smith

GUI Application:
Customer ID: demo
Password: Demo@123
Security Question: What is your mother's maiden name?
Security Answer: TestAnswer

JAVADOC DOCUMENTATION
All classes and public methods include comprehensive Javadoc comments including:
- Class-level descriptions with purpose
- Method descriptions with main and alternative sequences
- @param tags for all parameters
- @return tags for return values
- Precondition and step descriptions

DEPLOYMENT
The system is designed for educational purposes and demonstrates:
- Object-oriented design principles
- Encapsulation and data hiding
- Proper use of collections (HashMap, ArrayList)
- Input validation and error handling
- Session management
- Payment processing simulation
- GUI development with Java Swing
- Event-driven programming
- MVC separation of concerns