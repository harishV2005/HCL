CREATE TABLE customers (customer_id INT PRIMARY KEY,customer_name VARCHAR(100));

CREATE TABLE orders ( order_id INT PRIMARY KEY, customer_id INT,amount DECIMAL(10,2),FOREIGN KEY (customer_id) REFERENCES customers(customer_id));

INSERT INTO customers VALUES(801, 'Arun'),(802, 'Priya'),(803, 'Meena'),(804, 'Ravi');

INSERT INTO orders VALUES(8011, 801, 2500.00),(8012, 801, 3500.00),(8013, 802, 4200.00),(8014, 803, 1800.00);

SELECT c.customer_name, COUNT(o.order_id) AS order_count, CAST(COALESCE(SUM(o.amount), 0) AS DECIMAL(10,2)) AS total_spending FROM customers c LEFT JOIN orders o ON c.customer_id = o.customer_id GROUP BY c.customer_id, c.customer_name;