// CartItem.java
/**
 * Represents a single item in the shopping cart.
 * Links a product with its quantity.
 */
public class CartItem {
    private Product product;    // The product being purchased
    private int quantity;       // Quantity of this product

    /**
     * Constructs a CartItem with a product and quantity.
     * 
     * @param product The product to add to cart
     * @param quantity Number of units
     */
    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    /**
     * Calculates the subtotal for this cart item.
     * 
     * @return Sales price multiplied by quantity
     */
    public double getSubtotal() {
        return product.getSalesPrice() * quantity;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}