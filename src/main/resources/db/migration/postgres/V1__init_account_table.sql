create table if not exists account(
	account_id varchar(32) primary key, account_holder_name varchar(100), balance numeric(18,2), acc_type varchar(25)
	);

INSERT INTO account (account_id, account_holder_name, balance, acc_type) VALUES
('ACC1001', 'Ravi Kumar', 5000.00, 'SAVINGS'),
('ACC1002', 'Meena Iyer', 10000.00, 'CURRENT'),
('ACC1003', 'Arun Nair', 2500.00, 'SAVINGS'),
('ACC1004', 'Priya Das', 8000.00, 'CURRENT'),
('ACC1005', 'Karthik R', 1500.00, 'SAVINGS'),
('ACC1006', 'Sneha Joshi', 12000.00, 'CURRENT'),
('ACC1007', 'Vikram Singh', 3000.00, 'SAVINGS'),
('ACC1008', 'Divya Menon', 7000.00, 'CURRENT'),
('ACC1009', 'Ajay Patel', 4000.00, 'SAVINGS'),
('ACC1010', 'Neha Sharma', 9500.00, 'CURRENT'),
('ACC1011', 'Suresh Babu', 6000.00, 'SAVINGS'),
('ACC1012', 'Anita Rao', 11000.00, 'CURRENT'),
('ACC1013', 'Rahul Jain', 3500.00, 'SAVINGS'),
('ACC1014', 'Pooja Kapoor', 8700.00, 'CURRENT'),
('ACC1015', 'Manoj Pillai', 2200.00, 'SAVINGS'),
('ACC1016', 'Geeta Nair', 9800.00, 'CURRENT'),
('ACC1017', 'Rajesh Khanna', 5100.00, 'SAVINGS'),
('ACC1018', 'Lakshmi Iyer', 10200.00, 'CURRENT'),
('ACC1019', 'Nitin Verma', 2700.00, 'SAVINGS'),
('ACC1020', 'Swati Joshi', 8900.00, 'CURRENT'),
('ACC1021', 'Deepak Reddy', 3300.00, 'SAVINGS'),
('ACC1022', 'Kavita Mehra', 7600.00, 'CURRENT'),
('ACC1023', 'Arvind Rao', 4200.00, 'SAVINGS'),
('ACC1024', 'Meera Sinha', 9700.00, 'CURRENT'),
('ACC1025', 'Santosh Yadav', 2400.00, 'SAVINGS'),
('ACC1026', 'Ruchi Gupta', 8800.00, 'CURRENT'),
('ACC1027', 'Harish Kumar', 3100.00, 'SAVINGS'),
('ACC1028', 'Anjali Desai', 10400.00, 'CURRENT'),
('ACC1029', 'Ramesh Iyer', 2900.00, 'SAVINGS'),
('ACC1030', 'Bhavna Shah', 9300.00, 'CURRENT')
on conflict(account_id) do nothing;
