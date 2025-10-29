import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// ProductDAO.java
public class ProductDAO {

    public void addProduct(Product product) throws SQLException {
        String sql = "INSERT INTO products (name, sku, description, price) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, product.getName());
            stmt.setString(2, product.getSku());
            stmt.setString(3, product.getDescription());
            stmt.setDouble(4, product.getPrice());
            stmt.executeUpdate();

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    product.setId(generatedKeys.getInt(1));
                }
            }
        }
    }

    public Product getProductById(int id) throws SQLException {
        String sql = "SELECT * FROM products WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("sku"),
                        rs.getString("description"),
                        rs.getDouble("price")
                    );
                }
            }
        }
        return null;
    }

    public List<Product> getAllProducts() throws SQLException {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                products.add(new Product(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("sku"),
                    rs.getString("description"),
                    rs.getDouble("price")
                ));
            }
        }
        return products;
    }

    // ... add updateProduct, deleteProduct methods
}

// InventoryDAO.java
public class InventoryDAO {

    public void addOrUpdateInventoryItem(InventoryItem item) throws SQLException {
        // This query tries to insert, and if it's a duplicate (product_id, location_id),
        // it updates the quantity. This is specific to MySQL's ON DUPLICATE KEY UPDATE.
        // For other DBs, you might need a SELECT then an INSERT/UPDATE.
        String sql = "INSERT INTO inventory_items (product_id, location_id, quantity) VALUES (?, ?, ?) " +
                     "ON DUPLICATE KEY UPDATE quantity = quantity + VALUES(quantity)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, item.getProductId());
            stmt.setInt(2, item.getLocationId());
            stmt.setInt(3, item.getQuantity());
            stmt.executeUpdate();

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    item.setId(generatedKeys.getInt(1)); // For new inserts
                }
            }
        }
    }

    public List<InventoryItem> getInventoryByProductId(int productId) throws SQLException {
        List<InventoryItem> items = new ArrayList<>();
        String sql = "SELECT * FROM inventory_items WHERE product_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, productId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    items.add(new InventoryItem(
                        rs.getInt("id"),
                        rs.getInt("product_id"),
                        rs.getInt("location_id"),
                        rs.getInt("quantity")
                    ));
                }
            }
        }
        return items;
    }

    // ... add methods to get inventory by location, update quantity, etc.
}