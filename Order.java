import java.util.Date;
import java.util.List;
import java.util.ArrayList;

/**
 * Represents a completed customer order.
 * Stores order details including items, delivery, payment, and authorization.
 */
public class Order {
    private String orderId;       
    private Date orderDate;
    private String customerId;  
    private List<CartItem> items; 
    private String deliveryMethod;  
    private double deliveryFee;      
    private double total;              
    private String authorizationNumber; 

    /**
     * Constructs a new Order with all order details.
     * 
     * @param orderId Unique order identifier
     * @param customerId Customer ID who placed the order
     * @param items List of cart items ordered
     * @param deliveryMethod Delivery method (Mail or In-Store Pickup)
     * @param deliveryFee Delivery fee charged
     * @param total Total amount charged including tax and delivery
     * @param authorizationNumber Bank authorization code
     */
    public Order(String orderId, String customerId, List<CartItem> items,
                String deliveryMethod, double deliveryFee, double total,
                String authorizationNumber) {
        this.orderId = orderId;
        this.orderDate = new Date();  // Set to current date/time
        this.customerId = customerId;
        this.items = new ArrayList<>(items);  // Create defensive copy
        this.deliveryMethod = deliveryMethod;
        this.deliveryFee = deliveryFee;
        this.total = total;
        this.authorizationNumber = authorizationNumber;
    }

    public String getOrderId() { return orderId; }
    public Date getOrderDate() { return orderDate; }
    public String getCustomerId() { return customerId; }
    
    /**
     * Returns a copy of the order items to prevent external modification.
     */
    public List<CartItem> getItems() { return new ArrayList<>(items); }
    
    public String getDeliveryMethod() { return deliveryMethod; }
    public double getDeliveryFee() { return deliveryFee; }
    public double getTotal() { return total; }
    public String getAuthorizationNumber() { return authorizationNumber; }
}