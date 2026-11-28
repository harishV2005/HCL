CREATE TABLE customers (customer_id INT PRIMARY KEY,customer_name VARCHAR(100));

CREATE TABLE orders (order_id INT PRIMARY KEY,customer_id INT,amount DECIMAL(10,2),FOREIGN KEY (customer_id)REFERENCES customers(customer_id));

INSERT INTO customers VALUES(201, 'Arun'),(202, 'Priya'),(203, 'Meena'),(204, 'Ravi');

INSERT INTO orders VALUES(1001, 201, 2500.00),(1002, 201, 3500.00),(1003, 202, 4200.00),(1004, 203, 1800.00);

SELECT c.customer_name,o.order_id FROM customers c LEFT JOIN orders o ON c.customer_id = o.customer_id;