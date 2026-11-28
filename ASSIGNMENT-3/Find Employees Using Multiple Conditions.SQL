CREATE TABLE employees (employee_id INT,employee_name VARCHAR(100),department VARCHAR(50),experience_years INT,salary DECIMAL(10,2));

INSERT INTO employees VALUES(901, 'Karthik', 'IT', 5, 72000.00),(902, 'Priya', 'HR', 6, 68000.00),(903, 'Anjali', 'Data Science', 4, 85000.00),(904, 'Manoj', 'Engineering', 9, 90000.00),(905, 'Ravi', 'IT', 2, 55000.00),(906, 'Kavya', 'Engineering', 7, 78000.00),(907, 'Suresh', 'Finance', 5, 70000.00);

SELECT employee_name, department, experience_years, salary FROM employees WHERE department IN ('IT', 'Data Science', 'Engineering') AND experience_years BETWEEN 3 AND 8 AND employee_name LIKE '%a%';