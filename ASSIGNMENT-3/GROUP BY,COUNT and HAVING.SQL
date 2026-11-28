CREATE TABLE employees (employee_id INT PRIMARY KEY,employee_name VARCHAR(100),department VARCHAR(50));

INSERT INTO employees VALUES(401, 'Arun', 'IT'),(402, 'Priya', 'IT'),(403, 'Ravi', 'IT'),(404, 'Meena', 'HR'),(405, 'Karthik', 'Finance'),(406, 'Divya', 'HR');

SELECT department,COUNT(*) AS employee_count FROM employees GROUP BY department HAVING COUNT(*) > 2;