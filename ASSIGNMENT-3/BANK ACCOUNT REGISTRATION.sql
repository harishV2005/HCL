CREATE TABLE bank_accounts(account_id INT PRIMARY KEY,customer_name VARCHAR(100) NOT NULL,account_number VARCHAR(20) NOT NULL UNIQUE, balance DECIMAL(12,2),status VARCHAR(20) DEFAULT "Active");

INSERT INTO bank_accountsVALUES(401, 'Suresh Kumar', 'ACC10001', 25000.00),(402, 'Anitha Devi', 'ACC10002', 45000.00),(403, 'Mohan Raj', 'ACC10003', 18000.00);