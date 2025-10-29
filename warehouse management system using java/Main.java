import java.sql.SQLException;
import java.util.List;

public class WMSApp {
    public static void main(String[] args) {
        // This is a very basic demonstration. In a real app, you'd have a GUI or web interface.
        WarehouseService service = new WarehouseService();

        try {
            // 1. Add some products
            Product product1 = new Product(0, "Laptop X1", "LTX1-A", "High-performance laptop", 1200.00);
            service.addNewProduct(product1); // ID will be set by DAO
            Product product2 = new Product(0, "Mouse M5", "MOU-M5", "Ergonomic wireless mouse", 35.50);
            service.addNewProduct(product2);

            // 2. Add some locations (you'd normally do this through a GUI)
            // For this demo, let's assume we know IDs 1 and 2 exist from prior setup or a LocationDAO.
            // In a real app, you'd add locations using LocationDAO first.
            // Example:
            // Location locA1 = new Location(0, "Aisle A-Shelf 1", "Picking", 100);
            // locationDAO.addLocation(locA1);
            // Location locB2 = new Location(0, "Aisle B-Shelf 2", "Storage", 500);
            // locationDAO.addLocation(locB2);
            int locationId1 = 1; // Assuming these IDs are valid in your DB
            int locationId2 = 2; // after running CREATE TABLE and inserting some locations

            // 3. Add stock to locations
            service.addStock(product1.getId(), locationId1, 10);
            service.addStock(product2.getId(), locationId1, 50);
            service.addStock(product1.getId(), locationId2, 20); // Add more of product1 to a different location

            // 4. List all products
            System.out.println("\n--- All Products ---");
            List<Product> products = service.listAllProducts();
            products.forEach(System.out::println);

            // 5. Check inventory for a specific product
            System.out.println("\n--- Inventory for Laptop X1 (" + product1.getSku() + ") ---");
            List<InventoryItem> laptopInventory = service.getProductInventory(product1.getId());
            laptopInventory.forEach(System.out::println);

        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
            e.printStackTrace();
        } catch (IllegalArgumentException e) {
            System.err.println("Business logic error: " + e.getMessage());
        }
    }
}