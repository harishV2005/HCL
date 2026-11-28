-- 1. Create the employees table
CREATE TABLE employees (employee_id INT PRIMARY KEY,employee_name VARCHAR(100),designation VARCHAR(50),experience_years INT,salary DECIMAL(10, 2),department VARCHAR(50));

INSERT INTO employees (employee_id, employee_name, designation, experience_years, salary, department)VALUES(9001, 'Manoj Kumar', 'Software Engineer', 6, 65000.00, 'Development'),(9002, 'Priya Raj', 'Software Engineer', 3, 52000.00, 'Development'),(9003, 'Sandeep Kumar', 'Senior Software Engineer', 7, 78000.00, 'Development'),(9004, 'Kavitha Devi', 'Software Engineer', 5, 60000.00, 'Testing'),(9005, 'Rahul Sharma', 'Technical Lead', 9, 95000.00, 'Development'),(9006, 'Divya Kumar', 'Software Engineer', 8, 72000.00, 'Development'),(9007, 'Arun Raj', 'Software Engineer', 4, 58000.00, 'Testing');

UPDATE employees SET designation = 'Senior Software Engineer', salary = salary * 1.12 WHERE designation = 'Software Engineer' AND experience_years >= 5;

