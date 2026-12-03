DROP DATABASE IF EXISTS employee_db;
CREATE DATABASE employee_db;
USE employee_db;

CREATE TABLE employee (
    id INT PRIMARY KEY AUTO_INCREMENT,
    email VARCHAR(100),
    name VARCHAR(100),
    department VARCHAR(100),
    salary INT
);

INSERT INTO employee(email, name, department, salary)
VALUES ('rahul@gmail.com', 'Rahul', 'IT', 50000);

INSERT INTO employee(email, name, department, salary)
VALUES ('priya@gmail.com', 'Priya', 'HR', 45000);

INSERT INTO employee(email, name, department, salary)
VALUES ('sakshi@gmail.com', 'Sakshi', 'Training', 95000);

SELECT * FROM employee;
