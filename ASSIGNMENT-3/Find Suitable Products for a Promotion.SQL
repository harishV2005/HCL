CREATE TABLE products (product_id INT,product_name VARCHAR(100),category VARCHAR(50),price DECIMAL(10,2));

INSERT INTO products VALUES(1001, 'Smart Watch', 'Electronics', 8500.00),(1002, 'Pro Keyboard', 'Accessories', 4500.00),(1003, 'Smart Monitor', 'Electronics', 28000.00),(1004, 'Basic Laptop', 'Computer', 42000.00),(1005, 'Pro Mouse', 'Accessories', 1800.00),(1006, 'Smart Laptop', 'Computer', 48000.00),(1007, 'Pro Camera', 'Camera', 35000.00);

SELECT product_id, product_name, category, price FROM products WHERE category IN ('Electronics', 'Accessories', 'Computer') AND price BETWEEN 2000 AND 50000
AND (product_name LIKE 'Smart%' OR product_name LIKE 'Pro%');