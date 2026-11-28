CREATE TABLE employees (employee_id INT,employee_name VARCHAR(100),department VARCHAR(50),salary DECIMAL(10,2));

INSERT INTO employees VALUES(201, 'Anitha', 'IT', 55000),(202, 'Bala', 'HR', 45000),(203, 'Deepak', 'Finance', 60000),(204, 'Kavya', 'Sales', 48000),(205, 'Naveen', 'IT', 52000);

select employee_name,department,salary from employees where department in("IT","Finance");


