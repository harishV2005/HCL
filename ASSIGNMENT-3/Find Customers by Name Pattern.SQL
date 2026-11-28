CREATE TABLE customers (customer_id INT,customer_name VARCHAR(100),city VARCHAR(50),membership VARCHAR(30));

INSERT INTO customers VALUES(401, 'Arun Kumar', 'Chennai', 'Gold'),(402, 'Priya', 'Coimbatore', 'Silver'),(403, 'Anitha', 'Madurai', 'Gold'),(404, 'Ravi', 'Salem', 'Bronze'),(405, 'Ajay', 'Chennai', 'Silver');

select customer_id,customer_name from customers where customer_name like 'A%';