// Product.java
public class Product {
    private int id;
    private String name;
    private String sku;
    private String description;
    private double price;

    // Constructor
    public Product(int id, String name, String sku, String description, double price) {
        this.id = id;
        this.name = name;
        this.sku = sku;
        this.description = description;
        this.price = price;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return "Product{" +
               "id=" + id +
               ", name='" + name + '\'' +
               ", sku='" + sku + '\'' +
               ", price=" + price +
               '}';
    }
}

// Location.java
public class Location {
    private int id;
    private String code;
    private String type;
    private int capacity;

    public Location(int id, String code, String type, int capacity) {
        this.id = id;
        this.code = code;
        this.type = type;
        this.capacity = capacity;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    @Override
    public String toString() {
        return "Location{" +
               "id=" + id +
               ", code='" + code + '\'' +
               ", type='" + type + '\'' +
               ", capacity=" + capacity +
               '}';
    }
}

// InventoryItem.java
public class InventoryItem {
    private int id;
    private int productId;
    private int locationId;
    private int quantity;

    public InventoryItem(int id, int productId, int locationId, int quantity) {
        this.id = id;
        this.productId = productId;
        this.locationId = locationId;
        this.quantity = quantity;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }
    public int getLocationId() { return locationId; }
    public void setLocationId(int locationId) { this.locationId = locationId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    @Override
    public String toString() {
        return "InventoryItem{" +
               "id=" + id +
               ", productId=" + productId +
               ", locationId=" + locationId +
               ", quantity=" + quantity +
               '}';
    }
}