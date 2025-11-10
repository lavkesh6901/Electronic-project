-- Insert sample admin user (password: admin123)
INSERT INTO users (id, email, password, first_name, last_name, phone, role)
VALUES (1, 'admin@electrorepair.com', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.AQubh4a', 'Admin', 'User', '+1 (555) 123-4567', 'ADMIN');

-- Insert sample products
INSERT INTO products (id, name, description, price, category, brand, stock_quantity, image_url) VALUES
(1, 'iPhone 14 Pro', 'Latest Apple smartphone with advanced camera system and A16 Bionic chip', 999.99, 'Smartphones', 'Apple', 50, '/images/products/iphone14.jpg'),
(2, 'Samsung Galaxy S23', 'Powerful Android smartphone with Snapdragon 8 Gen 2 processor', 899.99, 'Smartphones', 'Samsung', 75, '/images/products/galaxy-s23.jpg'),
(3, 'MacBook Pro 16"', 'Professional laptop with M2 Pro chip for creative work and development', 2399.99, 'Laptops', 'Apple', 25, '/images/products/macbook-pro.jpg'),
(4, 'Dell XPS 15', 'High-performance Windows laptop with 4K display and Intel i9 processor', 1799.99, 'Laptops', 'Dell', 40, '/images/products/dell-xps.jpg'),
(5, 'Sony WH-1000XM4', 'Industry-leading noise-canceling wireless headphones', 349.99, 'Audio', 'Sony', 100, '/images/products/sony-headphones.jpg'),
(6, 'iPad Air 5th Gen', 'Powerful tablet with M1 chip and Liquid Retina display', 599.99, 'Tablets', 'Apple', 60, '/images/products/ipad-air.jpg'),
(7, 'Samsung Galaxy Tab S8', 'Premium Android tablet with S Pen included', 699.99, 'Tablets', 'Samsung', 45, '/images/products/galaxy-tab.jpg'),
(8, 'Apple Watch Series 8', 'Advanced smartwatch with health monitoring features', 399.99, 'Accessories', 'Apple', 80, '/images/products/apple-watch.jpg'),
(9, 'Logitech MX Master 3', 'Wireless mouse with precision scrolling and ergonomic design', 99.99, 'Accessories', 'Logitech', 120, '/images/products/mx-master.jpg'),
(10, 'Anker PowerCore 20000', 'High-capacity portable power bank with fast charging', 49.99, 'Accessories', 'Anker', 200, '/images/products/powerbank.jpg');