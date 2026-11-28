DROP TABLE IF EXISTS inventory;

CREATE TABLE inventory (product_id INT,product_name VARCHAR(100),category VARCHAR(50),stock_quantity INT,status VARCHAR(30));

UPDATE inventory SET stock_quantity = stock_quantity + 20, status = 'In Stock' WHERE category IN ('Electronics', 'Accessories') AND stock_quantity < 10;