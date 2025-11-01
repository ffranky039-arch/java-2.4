CREATE DATABASE IF NOT EXISTS testdb;
USE testdb;

CREATE TABLE IF NOT EXISTS Employee (
    EmpID INT PRIMARY KEY AUTO_INCREMENT,
    Name VARCHAR(50),
    Salary DOUBLE
);

INSERT INTO Employee (Name, Salary) VALUES
('Alice', 50000),
('Bob', 60000),
('Charlie', 55000);