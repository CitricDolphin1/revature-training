CREATE DATABASE IF NOT EXISTS wipro;
USE wipro;
SET SQL_SAFE_UPDATES = 0; -- allow update/delet without a key

CREATE TABLE Employees (
    EmployeeID   INT PRIMARY KEY,
    FirstName    VARCHAR(50),
    LastName     VARCHAR(50),
    Salary       DECIMAL(10, 2),
    HireDate     DATE,
    DepartmentID INT
);

DESC Employees; -- view schema

INSERT INTO Employees
VALUES (3, 'Gini', 'Harker', 50000.0, '2026-11-30', 2);

SELECT * FROM Employees;

INSERT INTO Employees(EmployeeID, LastName, HireDate, Salary, DepartmentID)
VALUES (5, 'Clif', '2025-01-01', 75000.0, 1);

INSERT INTO Employees VALUES
  (6,  'Sarah',  'Brown',    53000.00, '2024-05-25', 5),
  (7,  'Laura',  'Davis',    51000.00, '2024-07-10', 3),
  (8,  'Robert', 'Miller',   45000.00, '2024-08-01', 1),
  (11, 'Nina',   'Anderson', 60000.00, '2024-10-05', 3),
  (13, 'Sophia', 'Martinez', 49000.00, '2024-01-30', 6),
  (14, 'John',   'Brown',    53000.00, '2024-02-25', 3),
  (16, 'Liam',   'Harris',   75000.00, '2024-04-25', 5),
  (17, 'Olivia', 'Clark',    52000.00, '2024-05-15', 2),
  (18, 'Ethan',  'Adams',    47000.00, '2024-06-30', 6);

SELECT Firstname, Lastname FROM Employees;

CREATE TABLE Department(
    DepartmentID INT AUTO_INCREMENT PRIMARY KEY,
    DepartmentName VARCHAR(100) NOT NULL,
    Location VARCHAR(100)
);

INSERT INTO Department (DepartmentName, Location)
VALUES ('HR', 'Hydrabad');

SELECT * FROM Department;

CREATE TABLE Employee (
    EmployeeID   INT AUTO_INCREMENT PRIMARY KEY,
    FirstName    VARCHAR(50) NOT NULL,
    LastName     VARCHAR(50) NOT NULL,
    Salary       DECIMAL(10, 2),
    HireDate     DATE,
    DepartmentID INT,
    FOREIGN KEY (DepartmentID)
        REFERENCES Department(DepartmentID)
        ON DELETE SET NULL ON UPDATE CASCADE
);

INSERT INTO Employee
VALUES (3, 'Gini', 'Harker', 50000.0, '2026-11-30', 1);

SELECT * FROM Employee;

-- CHECK, DEFAULT, NOT NULL, UNIQUE (slide 12)
CREATE TABLE Contractor (
  ContractorID INT AUTO_INCREMENT PRIMARY KEY,
  FirstName    VARCHAR(50)  NOT NULL,
  LastName     VARCHAR(50)  NOT NULL,
  Email        VARCHAR(100) UNIQUE,
  PhoneNumber  VARCHAR(20),
  StartDate    DATE NOT NULL,
  EndDate      DATE,
  Project      VARCHAR(100),
  Status       VARCHAR(10) DEFAULT 'Active',
  CHECK (Status IN ('Active', 'Inactive')),
  CHECK (EndDate IS NULL OR EndDate >= StartDate)
);

INSERT INTO Contractor (FirstName, LastName, Email, PhoneNumber, StartDate, EndDate, Project, Status)
VALUES
    ('Alice', 'Smith',   'alice.smith@example.com', '555-5678', '2024-02-01', NULL,         'App Development',    'Active'),
    ('Bob',   'Johnson', 'bob.johnson@example.com', '555-8765', '2024-03-01', '2024-06-01', 'Database Migration', 'Inactive'),
    ('Eve',   'Davis',   'eve.davis@example.com',   '555-4321', '2024-01-10', NULL,         'SEO Optimization',   'Active');

INSERT INTO Contractor (FirstName, LastName, Email, PhoneNumber, StartDate, EndDate, Project, Status)
VALUES
    ('John', 'Berry', 'jBerry@gmail.com', '638-9887', '2024-02-01', '2030-03-01', 'System Management', 'Active');

ALTER TABLE Employee
    ADD CONSTRAINT chk_salary CHECK (Salary > 0);

START TRANSACTION;
UPDATE Department SET DepartmentID  = 10 WHERE DepartmentID = 1;
DELETE FROM Department WHERE DepartmentID = 10;
SELECT * FROM Department;
SELECT * FROM Employee;
ROLLBACK;

