-- Step 1: Drop existing tables
CREATE TABLE departments (department_id INT PRIMARY KEY,department_name VARCHAR(100));

CREATE TABLE employees ( employee_id INT PRIMARY KEY, employee_name VARCHAR(100), department_id INT, FOREIGN KEY (department_id) REFERENCES departments(department_id));

CREATE TABLE sales (sale_id INT PRIMARY KEY,employee_id INT,amount DECIMAL(10,2), FOREIGN KEY (employee_id) REFERENCES employees(employee_id));

INSERT INTO departments VALUES(1, 'IT'),(2, 'Sales'),(3, 'Finance');

INSERT INTO employees VALUES(901, 'Arun', 1),(902, 'Priya', 1),(903, 'Ravi', 2),(904, 'Meena', 2),(905, 'Karthik', 3);

INSERT INTO sales VALUES(9001, 901, 30000.00),(9002, 902, 28000.00),(9003, 903, 20000.00),(9004, 904, 25000.00),(9005, 905, 60000.00);

SELECT d.department_name, CAST(SUM(s.amount) AS DECIMAL(10,2)) AS total_sales FROM employees e INNER JOIN departments d ON e.department_id = d.department_id INNER JOIN sales s ON e.employee_id = s.employee_id GROUP BY d.department_id, d.department_name HAVING SUM(s.amount) > 50000;