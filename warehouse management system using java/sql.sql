-- products table
CREATE TABLE products (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    sku VARCHAR(100) UNIQUE NOT NULL,
    description TEXT,
    price DECIMAL(10, 2)
);

-- locations table
CREATE TABLE locations (
    id INT PRIMARY KEY AUTO_INCREMENT,
    code VARCHAR(50) UNIQUE NOT NULL, -- e.g., "Aisle 01-Shelf 03-Bin 02"
    type VARCHAR(50), -- e.g., "Storage", "Picking", "Receiving"
    capacity INT
);

-- inventory_items table (many-to-many relationship with quantity)
CREATE TABLE inventory_items (
    id INT PRIMARY KEY AUTO_INCREMENT,
    product_id INT NOT NULL,
    location_id INT NOT NULL,
    quantity INT NOT NULL DEFAULT 0,
    FOREIGN KEY (product_id) REFERENCES products(id),
    FOREIGN KEY (location_id) REFERENCES locations(id),
    UNIQUE (product_id, location_id) -- A product can only be in one place at a given quantity
);

-- users table (for authentication)
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(100) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL -- e.g., "Admin", "Warehouse Staff"
);