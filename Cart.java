import java.util.ArrayList;
import java.util.List;

/**
 * Represents a shopping cart that holds selected items.
 * Manages cart items and calculates totals with tax.
 */
public class Cart {
    private List<CartItem> items;           // List of items in the cart
    private static final double TAX_RATE = 0.08;  // 8% tax rate

    /**
     * Constructs an empty shopping cart.
     */
    public Cart() {
        this.items = new ArrayList<>();
    }

    /**
     * Adds a product to the cart with specified quantity.
     * If the product already exists in cart, increases its quantity.
     * 
     * @param product The product to add
     * @param quantity Number of units to add
     */
    public void addItem(Product product, int quantity) {
        // Check if product already exists in cart
        for (CartItem item : items) {
            if (item.getProduct().getProductId().equals(product.getProductId())) {
                // Product exists, increase quantity
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        // Product doesn't exist, add new cart item
        items.add(new CartItem(product, quantity));
    }

    /**
     * Calculates the subtotal of all items before tax.
     * 
     * @return Sum of all cart item subtotals
     */
    public double getSubtotal() {
        return items.stream().mapToDouble(CartItem::getSubtotal).sum();
    }

    /**
     * Calculates the tax amount based on subtotal.
     * 
     * @return Tax amount (subtotal * tax rate)
     */
    public double getTax() {
        return getSubtotal() * TAX_RATE;
    }

    /**
     * Calculates the total including tax.
     * 
     * @return Subtotal plus tax
     */
    public double getTotal() {
        return getSubtotal() + getTax();
    }

    /**
     * Removes all items from the cart.
     */
    public void clear() {
        items.clear();
    }

    /**
     * Returns a copy of the cart items list.
     * 
     * @return New ArrayList containing cart items
     */
    public List<CartItem> getItems() { 
        return new ArrayList<>(items); 
    }

    /**
     * Checks if the cart is empty.
     * 
     * @return true if cart has no items, false otherwise
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }
}