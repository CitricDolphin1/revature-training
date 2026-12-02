
CREATE DATABASE IF NOT EXISTS wipro;
USE wipro;
SET SQL_SAFE_UPDATES = 0;   -- allow UPDATE/DELETE without a key (turned back on at the end)

-- ---------------------------------------------------------------------
-- RESET (makes the script re-runnable)
-- ---------------------------------------------------------------------
DROP VIEW IF EXISTS vw_EmployeeDept;
DROP VIEW IF EXISTS vw_HighEarners;
DROP PROCEDURE IF EXISTS sp_DeptRaise;
DROP FUNCTION IF EXISTS fn_SalaryBand;
DROP TABLE IF EXISTS EmployeeProject, Project, SalaryAudit, Employee,
                     OrderDetails, Orders, Department, Contractor,
                     Customers, HighEarners, Ticket, DropDemo, Staff, Employees;


-- =====================================================================
-- MODULE 01 · DATABASE FUNDAMENTALS
-- =====================================================================

-- Schema (slide 8)
CREATE TABLE Employees (
    EmployeeID   INT PRIMARY KEY,
    FirstName    VARCHAR(50),
    LastName     VARCHAR(50),
    Salary       DECIMAL(10, 2),
    HireDate     DATE,
    DepartmentID INT
);
DESC Employees;              -- view the schema

-- Sample data: the 13 rows used throughout the deck
-- (these are also the INSERT forms taught in Module 6, slide 27)

-- 1 · all columns, in table order
INSERT INTO Employees
VALUES (3, 'Gini', 'Farera', 45560, '2023-01-01', 20);

-- 2 · column list in any order
INSERT INTO Employees (EmployeeID, LastName, Salary, HireDate, DepartmentID, FirstName)
VALUES (4, 'Williams', 70000.00, '2024-04-05', 4, 'Michael');

-- 3 · fewer columns (LastName becomes NULL)
INSERT INTO Employees (EmployeeID, Salary, HireDate, DepartmentID, FirstName)
VALUES (5, 70000.00, '2024-04-05', 20, 'Mike');

-- 4 · several rows in one statement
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

-- employee with no department
INSERT INTO Employees (EmployeeID, FirstName, LastName, Salary, HireDate)
VALUES (19, 'Ethan', 'Adams', 47000.00, '2024-06-30');

-- Tables, rows and columns (slide 7)
SELECT * FROM Employees;
SELECT firstName, lastName FROM Employees;


-- =====================================================================
-- MODULE 02 · KEYS AND CONSTRAINTS
-- =====================================================================

-- Primary key and foreign key (slide 11)
CREATE TABLE Department (
    DepartmentID   INT AUTO_INCREMENT PRIMARY KEY,
    DepartmentName VARCHAR(100) NOT NULL,
    Location       VARCHAR(100)
);
INSERT INTO Department (DepartmentName, Location) VALUES ('HR', 'Hydrabad');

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

-- EXPECTED ERROR 1452: there is no department 99
-- INSERT INTO Employee (FirstName, LastName, DepartmentID) VALUES ('Asha', 'Rao', 99);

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

-- add a rule to an existing table
ALTER TABLE Employee
  ADD CONSTRAINT chk_salary CHECK (Salary > 0);

-- Referential integrity: ON DELETE / ON UPDATE (slide 13)
-- Employee was created with ON DELETE SET NULL, ON UPDATE CASCADE.
-- Demo inside a transaction, then rolled back so HR stays as ID 1.
START TRANSACTION;
UPDATE Department SET DepartmentID = 10 WHERE DepartmentID = 1;
-- every Employee in department 1 now shows DepartmentID = 10
DELETE FROM Department WHERE DepartmentID = 10;
-- those employees keep their rows; DepartmentID becomes NULL
ROLLBACK;

CREATE TABLE Orders (
    OrderID   INT AUTO_INCREMENT PRIMARY KEY,
    OrderDate DATE
);
CREATE TABLE OrderDetails (
    OrderDetailID INT AUTO_INCREMENT PRIMARY KEY,
    OrderID       INT,
    ProductName   VARCHAR(100),
    Quantity      INT,
    Price         DECIMAL(10, 2),
    CONSTRAINT fk_orderdetails_order FOREIGN KEY (OrderID) REFERENCES Orders(OrderID)
);

ALTER TABLE OrderDetails
DROP FOREIGN KEY
fk_orderdetails_order;

DESC OrderDetails;

ALTER TABLE OrderDetails
ADD CONSTRAINT fk_order FOREIGN KEY (OrderID)
    REFERENCES Orders(OrderID) ON DELETE CASCADE;

-- Many to many relationship
CREATE TABLE Project (
  ProjectID   INT AUTO_INCREMENT PRIMARY KEY,
  ProjectName VARCHAR(100) NOT NULL,
  StartDate   DATE
);

-- "Junction table" / Linking Table
CREATE TABLE EmployeeProject (
  EmployeeID INT,
  ProjectID  INT,
  Role       VARCHAR(50) DEFAULT 'Developer',
  PRIMARY KEY (EmployeeID, ProjectID),      -- composite key
  FOREIGN KEY (EmployeeID)
    REFERENCES Employee(EmployeeID) ON DELETE CASCADE,
  FOREIGN KEY (ProjectID)
    REFERENCES Project(ProjectID) ON DELETE CASCADE
);

DESC EmployeeProject;

-- DDL: Data Definition Language
-- DML: Data Modification Language
-- DQL: Data Query Language
-- DCL: Data Control Language
-- TCL: Transaction Control Language

SHOW DATABASES;
SHOW TABLES;

GRANT SELECT ON wipro.Employees TO 'wiprouser1'; -- TCL, Changing who is allowed to do what

ALTER TABLE Employees
    ADD COLUMN Email VARCHAR(100);
ALTER TABLE Employees
    ADD COLUMN Phone VARCHAR(20) AFTER LastName;

ALTER TABLE Employees
    MODIFY COLUMN FirstName VARCHAR(80) NOT NULL;

ALTER TABLE Employees
    CHANGE COLUMN Phone PhoneNo VARCHAR(20);

ALTER TABLE Employees
    DROP COLUMN Email;

DESC Employees;

CREATE TABLE DropDemo
    AS SELECT * FROM Employees;

SELECT * FROM DropDemo;

DELETE FROM DropDemo WHERE DepartmentID IS NULL;   -- DML: some rows, can roll back
TRUNCATE TABLE DropDemo;                           -- DDL: all rows, keeps structure

DESC DropDemo;

-- Table aliases (slide 32)
SELECT e.EmployeeID, e.FirstName, d.DepartmentName
FROM Employees AS e                       -- e and d are table aliases
JOIN Department AS d ON e.DepartmentID = d.DepartmentID;

-- FULL OUTER JOIN = LEFT UNION RIGHT (slide 34)
SELECT e.EmployeeID, e.FirstName, d.DepartmentName
FROM Employees e
LEFT JOIN Department d ON e.DepartmentID = d.DepartmentID
UNION
SELECT e.EmployeeID, e.FirstName, d.DepartmentName
FROM Employees e
RIGHT JOIN Department d ON e.DepartmentID = d.DepartmentID;

SELECT NOW(), CURDATE();

EXPLAIN SELECT * FROM Employees;


CREATE FUNCTION fn_SalaryBand(p_salary DECIMAL(10,2))
RETURNS VARCHAR(10)
DETERMINISTIC
RETURN (
    CASE
        WHEN p_salary < 50000 THEN 'Low'
        WHEN p_salary < 70000 THEN 'Medium'
        ELSE 'High'
    END
); 









