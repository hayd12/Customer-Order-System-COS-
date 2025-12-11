/**
 * Represents a product in the catalog.
 * Contains product information and pricing details.
 */
public class Product {
    private String productId;
    private String name;        
    private String description;
    private double regularPrice;
    private double salesPrice;

    /**
     * Constructs a new Product with pricing information.
     * 
     * @param productId Unique product identifier
     * @param name Product name
     * @param description Product description
     * @param regularPrice Original price
     * @param salesPrice Current sale price
     */
    public Product(String productId, String name, String description, 
                  double regularPrice, double salesPrice) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.regularPrice = regularPrice;
        this.salesPrice = salesPrice;
    }

    public String getProductId() { return productId; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getRegularPrice() { return regularPrice; }
    public double getSalesPrice() { return salesPrice; }
}
