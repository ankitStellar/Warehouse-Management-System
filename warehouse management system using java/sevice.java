import java.sql.SQLException;
import java.util.List;

// WarehouseService.java
public class WarehouseService {
    private ProductDAO productDAO;
    private LocationDAO locationDAO; // Assuming you create this
    private InventoryDAO inventoryDAO;

    public WarehouseService() {
        this.productDAO = new ProductDAO();
        this.locationDAO = new LocationDAO(); // Initialize
        this.inventoryDAO = new InventoryDAO();
    }

    public void addNewProduct(Product product) throws SQLException {
        // Add business rules here, e.g., check for unique SKU before adding
        if (product.getSku() == null || product.getSku().trim().isEmpty()) {
            throw new IllegalArgumentException("SKU cannot be empty.");
        }
        // Potentially check if product with SKU already exists
        productDAO.addProduct(product);
        System.out.println("Added new product: " + product.getName());
    }

    public void addStock(int productId, int locationId, int quantity) throws SQLException {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive.");
        }
        // Before adding, you might want to check if the product and location actually exist.
        Product product = productDAO.getProductById(productId);
        Location location = locationDAO.getLocationById(locationId); // Assume getLocationById exists

        if (product == null) {
            throw new IllegalArgumentException("Product with ID " + productId + " not found.");
        }
        if (location == null) {
            throw new IllegalArgumentException("Location with ID " + locationId + " not found.");
        }

        InventoryItem item = new InventoryItem(0, productId, locationId, quantity); // ID 0 for new item
        inventoryDAO.addOrUpdateInventoryItem(item);
        System.out.println("Added " + quantity + " units of " + product.getName() + " to location " + location.getCode());
    }

    public List<Product> listAllProducts() throws SQLException {
        return productDAO.getAllProducts();
    }

    public List<InventoryItem> getProductInventory(int productId) throws SQLException {
        return inventoryDAO.getInventoryByProductId(productId);
    }

    // ... other business methods like fulfillOrder, moveStock, generateReport
}