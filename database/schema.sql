-- College Canteen Food Ordering System Database Schema

CREATE DATABASE IF NOT EXISTS college_canteen;
USE college_canteen;

-- Drop existing tables if they exist (for fresh setup)
DROP TABLE IF EXISTS order_items;
DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS food_items;
DROP TABLE IF EXISTS categories;
DROP TABLE IF EXISTS users;

-- Create Users table
CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(15),
    role ENUM('student', 'admin') DEFAULT 'student',
    password VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create Categories table
CREATE TABLE categories (
    category_id INT PRIMARY KEY AUTO_INCREMENT,
    category_name VARCHAR(50) NOT NULL,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create Food Items table
CREATE TABLE food_items (
    item_id INT PRIMARY KEY AUTO_INCREMENT,
    item_name VARCHAR(100) NOT NULL,
    description TEXT,
    price DECIMAL(10, 2) NOT NULL,
    category_id INT,
    availability BOOLEAN DEFAULT TRUE,
    image_url VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (category_id) REFERENCES categories(category_id) ON DELETE SET NULL
);

-- Create Orders table
CREATE TABLE orders (
    order_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    order_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    total_amount DECIMAL(10, 2) NOT NULL,
    status ENUM('pending', 'confirmed', 'preparing', 'ready', 'completed', 'cancelled') DEFAULT 'pending',
    notes TEXT,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- Create Order Items table
CREATE TABLE order_items (
    order_item_id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT,
    item_id INT,
    quantity INT NOT NULL CHECK (quantity > 0),
    subtotal DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders(order_id) ON DELETE CASCADE,
    FOREIGN KEY (item_id) REFERENCES food_items(item_id) ON DELETE CASCADE
);

-- Insert default categories
INSERT INTO categories (category_name, description) VALUES 
('Beverages', 'Hot and cold drinks'),
('Snacks', 'Light snacks and appetizers'),
('Main Course', 'Full meals and main dishes'),
('Desserts', 'Sweet treats and desserts');

-- Insert sample food items
INSERT INTO food_items (item_name, description, price, category_id, availability) VALUES
-- Beverages
('Tea', 'Hot tea with milk and sugar', 10.00, 1, TRUE),
('Coffee', 'Hot coffee with milk', 15.00, 1, TRUE),
('Cold Drink', 'Chilled soft drink', 20.00, 1, TRUE),
('Fresh Lime', 'Fresh lime water', 15.00, 1, TRUE),
('Lassi', 'Traditional yogurt drink', 25.00, 1, TRUE),

-- Snacks
('Samosa', 'Crispy fried pastry with potato filling', 20.00, 2, TRUE),
('Vada Pav', 'Mumbai street food with potato fritter', 25.00, 2, TRUE),
('Pakora', 'Mixed vegetable fritters', 30.00, 2, TRUE),
('Sandwich', 'Grilled vegetable sandwich', 35.00, 2, TRUE),
('Chaat', 'Spicy street food snack', 25.00, 2, TRUE),

-- Main Course
('Veg Thali', 'Complete vegetarian meal with rice, dal, sabzi, roti', 80.00, 3, TRUE),
('Paneer Curry', 'Paneer curry with 2 rotis', 70.00, 3, TRUE),
('Fried Rice', 'Vegetable fried rice', 60.00, 3, TRUE),
('Dal Rice', 'Lentils with steamed rice', 50.00, 3, TRUE),
('Chole Bhature', 'Spiced chickpeas with fried bread', 65.00, 3, TRUE),

-- Desserts
('Ice Cream', 'Vanilla ice cream scoop', 30.00, 4, TRUE),
('Gulab Jamun', 'Sweet milk dumplings (2 pieces)', 25.00, 4, TRUE),
('Kulfi', 'Traditional Indian ice cream', 35.00, 4, TRUE),
('Ras Malai', 'Sweet cottage cheese dessert', 40.00, 4, TRUE),
('Jalebi', 'Sweet pretzel-shaped dessert', 30.00, 4, TRUE);

-- Insert sample users
INSERT INTO users (name, email, phone, role, password) VALUES 
('Admin User', 'admin@college.edu', '9999999999', 'admin', 'admin123'),
('Test Student', 'student@college.edu', '8888888888', 'student', 'student123');

-- Create indexes for better performance
CREATE INDEX idx_user_email ON users(email);
CREATE INDEX idx_food_category ON food_items(category_id);
CREATE INDEX idx_food_availability ON food_items(availability);
CREATE INDEX idx_order_user ON orders(user_id);
CREATE INDEX idx_order_status ON orders(status);
CREATE INDEX idx_order_date ON orders(order_date);

SHOW TABLES;
SELECT 'Database setup completed successfully!' as message;
