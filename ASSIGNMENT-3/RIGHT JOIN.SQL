CREATE TABLE departments (department_id INT PRIMARY KEY,department_name VARCHAR(100));

CREATE TABLE employees (employee_id INT PRIMARY KEY,employee_name VARCHAR(100),department_id INT,FOREIGN KEY (department_id) REFERENCES departments(department_id));

INSERT INTO departments VALUES(1, 'IT'),(2, 'HR'),(3, 'Finance'),(4, 'Sales');

INSERT INTO employees VALUES(701, 'Anitha', 1),(702, 'Bala', 2),(703, 'Deepak', 1),(704, 'Kavya', 3);

SELECT e.employee_name,d.department_name FROM employees e RIGHT JOIN departments d ON e.department_id = d.department_id;