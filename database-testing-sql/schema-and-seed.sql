-- ============================================================================
-- 1. CREACIÓN DE TABLAS (DDL) - Modelo E-Commerce Automation Exercise
-- ============================================================================

CREATE TABLE users (
    user_id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE products (
    product_id INT PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    category VARCHAR(50) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    stock INT NOT NULL CHECK (stock >= 0)
);

CREATE TABLE orders (
    order_id INT PRIMARY KEY,
    user_id INT NOT NULL,
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    total_amount DECIMAL(10, 2) NOT NULL,
    status VARCHAR(30) NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);

CREATE TABLE order_items (
    item_id INT PRIMARY KEY,
    order_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL CHECK (quantity > 0),
    unit_price DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders(order_id),
    FOREIGN KEY (product_id) REFERENCES products(product_id)
);

-- ============================================================================
-- 2. INSERCIÓN DE DATOS DE PRUEBA (DML / Seed Data)
-- ============================================================================

INSERT INTO users (user_id, name, email, password_hash) VALUES
(1, 'Juan Perez', 'juan.perez@test.com', '$2y$10$eImiTXuWVxfM37uY4JANjQ=='),
(2, 'Maria Gomez', 'maria.gomez@test.com', '$2y$10$92IXUNpkjO0rOQ5byMi.Ye==');

INSERT INTO products (product_id, name, category, price, stock) VALUES
(101, 'Blue Top', 'Women > Tops', 500.00, 15),
(102, 'Men Tshirt', 'Men > Tshirts', 400.00, 8),
(103, 'Sleeveless Dress', 'Women > Dress', 1000.00, 0);

INSERT INTO orders (order_id, user_id, total_amount, status) VALUES
(5001, 1, 1400.00, 'COMPLETED'),
(5002, 2, 500.00, 'PENDING');

INSERT INTO order_items (item_id, order_id, product_id, quantity, unit_price) VALUES
(1, 5001, 101, 2, 500.00), -- 2 x 500 = 1000
(2, 5001, 102, 1, 400.00), -- 1 x 400 = 400 (Total orden 5001 = 1400)
(3, 5002, 101, 1, 500.00); -- 1 x 500 = 500 (Total orden 5002 = 500)
