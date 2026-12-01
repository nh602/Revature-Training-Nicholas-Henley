CREATE DATABASE IF NOT EXISTS wipro;
USE wipro;

SET SQL_SAFE_UPDATES = 0;   -- allow UPDATE/DELETE without a key (turned back on at the end)

CREATE TABLE Employees (
    EmployeeID   INT PRIMARY KEY,
    FirstName    VARCHAR(50),
    LastName     VARCHAR(50),
    Salary       DECIMAL(10, 2),
    HireDate     DATE,
    DepartmentID INT
);

DESC Employees;

INSERT INTO Employees
VALUES (3, 'Gini', 'Harker', 50000.00, '2026-05-05', 2);

SELECT * FROM Employees;

INSERT INTO Employees (EmployeeID, LastName, HireDate, Salary, DepartmentID)
VALUES (5, 'Clif', '2025-01-01', 75000.00, 1);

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
  
SELECT FirstName, LastName FROM Employees;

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

SELECT * FROM Department;

INSERT INTO Employee
VALUES (3, 'Gini', 'Harker', 50000.00, '2026-05-05', 1);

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
    ('Alice', 'Smith',   'alice.smith@example.com', '555-5678', '2024-02-01', NULL, 'App Development', 'Active'),
    ('Bob',   'Johnson', 'bob.johnson@example.com', '555-8765', '2024-03-01', '2024-06-01', 'Database Migration', 'Inactive'),
    ('Eve',   'Davis',   'eve.davis@example.com',   '555-4321', '2024-01-10', NULL, 'SEO Optimization', 'Active');
    
INSERT INTO CONTRACTOR (FirstName, LastName, Email, PhoneNumber, StartDate, EndDate, Project, Status)
VALUES
	('John', 'Berry', "jBerry@gmail.com", "638-9887", "2024-02-01", "2030-03-01", 'System Management', 'Active');
    
ALTER TABLE Employee
  ADD CONSTRAINT chk_salary CHECK (Salary > 0);
  
START TRANSACTION;
UPDATE Department SET DepartmentID=10 WHERE DepartmentID=1;
SELECT * FROM Department;
SELECT * FROM Employee;
DELETE FROM Department WHERE DepartmentID=10;
ROLLBACK;

ALTER TABLE Department AUTO_INCREMENT=2;
INSERT INTO Department  (DepartmentName, Location) VALUES ('Infrastructure', 'Albany');
DELETE FROM Department where DepartmentID=2;
COMMIT;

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

ALTER TABLE OrderDetails DROP FOREIGN KEY fk_orderdetails_order;
DESCRIBE OrderDetails;
ALTER TABLE OrderDetails ADD CONSTRAINT fk_order FOREIGN KEY (OrderID)
    REFERENCES Orders(OrderID) ON DELETE CASCADE;

-- Many-to-many relationship
CREATE TABLE Project (
  ProjectID   INT AUTO_INCREMENT PRIMARY KEY,
  ProjectName VARCHAR(100) NOT NULL,
  StartDate   DATE
);

CREATE TABLE EmployeeProject (              -- junction table
  EmployeeID INT,
  ProjectID  INT,
  Role       VARCHAR(50) DEFAULT 'Developer',
  PRIMARY KEY (EmployeeID, ProjectID),      -- composite key
  FOREIGN KEY (EmployeeID)
    REFERENCES Employee(EmployeeID) ON DELETE CASCADE,
  FOREIGN KEY (ProjectID)
    REFERENCES Project(ProjectID) ON DELETE CASCADE
);

DESCRIBE EmployeeProject;

-- Provide select permission on wipro Employees to wiprouser1
GRANT SELECT ON wipro.Employees TO 'wiprouser1';  

SHOW DATABASES;
SHOW TABLES;

-- ALTER TABLE: add, modify, change, drop, rename (slide 24)
ALTER TABLE Employees
    ADD COLUMN Email VARCHAR(100);
ALTER TABLE Employees
	ADD COLUMN Phone VARCHAR(20) AFTER LastName;
    
DESCRIBE Employees;

ALTER TABLE Employees
	MODIFY COLUMN FirstName VARCHAR(80) NOT NULL;
    
ALTER TABLE Employees
    CHANGE COLUMN Phone PhoneNo VARCHAR(20);
    
ALTER TABLE Employees
	DROP COLUMN Email;
ALTER TABLE Employees
	DROP COLUMN PhoneNo;
    
SELECT * FROM Employees;

DELETE FROM Employees WHERE EmployeeID = 5;

CREATE TABLE DropDemo 
	SELECT * FROM Employees;
    
SELECT * FROM DropDemo;

UPDATE DropDemo SET DepartmentID=NULL WHERE EmployeeID=6;

DELETE FROM DropDemo WHERE DepartmentID IS NULL;   -- DML: some rows, can roll back
TRUNCATE TABLE DropDemo;                           -- DDL: all rows, keeps structure

DESCRIBE DropDemo;

-- Table aliases (slide 32)
SELECT e.EmployeeID, e.FirstName, d.DepartmentName
FROM Employees AS e                       -- e and d are table aliases
JOIN Department AS d ON e.DepartmentID = d.DepartmentID;

SELECT e.FirstName, d.DepartmentName
FROM Employees e
INNER JOIN Department d ON e.DepartmentID = d.DepartmentID;

SELECT e.FirstName, d.DepartmentName
FROM Employees e
LEFT JOIN Department d ON e.DepartmentID = d.DepartmentID;

SELECT e.FirstName, d.DepartmentName
FROM Employees e
RIGHT JOIN Department d ON e.DepartmentID = d.DepartmentID;

-- FULL OUTER JOIN = LEFT UNION RIGHT (slide 34)
SELECT e.EmployeeID, e.FirstName, d.DepartmentName
FROM Employees e
LEFT JOIN Department d ON e.DepartmentID = d.DepartmentID
UNION
SELECT e.EmployeeID, e.FirstName, d.DepartmentName
FROM Employees e
RIGHT JOIN Department d ON e.DepartmentID = d.DepartmentID;

SELECT e.FirstName, d.DepartmentName
FROM Employees e
CROSS JOIN Department d;

SELECT * FROM EMPLOYEES;
SELECT * FROM DEPARTMENT;

ALTER TABLE Employees ADD ManagerID INT;

UPDATE Employees SET ManagerID=3 WHERE EmployeeID IN(16, 17, 7);

-- SELF-JOIN
SELECT e.FirstName AS Employee,
       m.FirstName AS Manager
FROM Employees e
LEFT JOIN Employees m ON e.ManagerID = m.EmployeeID;

-- Equi join
SELECT e.FirstName, d.DepartmentName
FROM Employees e, Department d
WHERE e.DepartmentID = d.DepartmentID;

SELECT * FROM Employees WHERE Salary > 50000.00;
SELECT * FROM Employees WHERE HireDate > '2023-05-06';

SELECT * FROM Employees WHERE Salary BETWEEN 60000 AND 70000;
SELECT * FROM Employees WHERE DepartmentID IN (1, 2, 4);

SELECT * FROM Employees WHERE FirstName NOT LIKE 'So%' AND Salary > 50000.00;
SELECT * FROM EMPLOYEES WHERE DepartmentID=3 OR Salary > 55000.00;

SELECT * FROM Employees ORDER BY LastName;
SELECT * FROM Employees ORDER BY LastName ASC;
SELECT * FROM Employees ORDER BY LastName DESC;

SELECT MIN(Salary)              AS MinSalary,
	MAX(SALARY) AS MaxSalary,
    COUNT(*) AS HeadCount
FROM Employees;

SELECT DepartmentID, COUNT(*)
FROM Employees
GROUP BY DepartmentID
ORDER BY DepartmentID;

SELECT DepartmentID,
       COUNT(*)              AS Headcount,
       SUM(Salary)           AS Payroll,
       ROUND(AVG(Salary), 2) AS AvgSalary,
       MIN(Salary)           AS MinSalary,
       MAX(Salary)           AS MaxSalary
FROM Employees
WHERE DepartmentID IS NOT NULL     -- filters rows
GROUP BY DepartmentID
HAVING COUNT(*) >= 2               -- filters groups
ORDER BY Payroll DESC;

SELECT * FROM Employees;

SELECT DISTINCT DepartmentID FROM Employees ORDER BY DepartmentID DESC;

SELECT * FROM Employees ORDER BY EmployeeID LIMIT 5;

SELECT EmployeeID, FirstName, Salary, 
	CASE
		WHEN Salary < 50000.00 THEN 'Low'
        WHEN Salary < 70000.00 THEN 'Medium'
        ELSE 'High'
	END AS SalaryBracket
FROM Employees;

SELECT FirstName, Salary
FROM Employees
WHERE Salary > (SELECT AVG(Salary) FROM Employees);

SELECT FirstName, DepartmentID
FROM Employees
WHERE DepartmentID = (
  SELECT DepartmentID
  FROM Employees
  WHERE Salary = (SELECT MAX(Salary) FROM Employees)
);

SELECT FirstName, DepartmentID
FROM Employees
WHERE DepartmentID = (
  SELECT DepartmentID
  FROM Employees
  WHERE Salary = (SELECT MAX(Salary) FROM Employees)
);

SELECT FirstName, Salary FROM Employees
WHERE Salary > ANY (SELECT Salary FROM Employees WHERE DepartmentID = 3);

SELECT FirstName, Salary FROM Employees
WHERE Salary > ALL (SELECT Salary FROM Employees WHERE DepartmentID = 3);


WITH DeptAvg AS (
    SELECT DepartmentID, AVG(Salary) AS AvgSal
    FROM Employees
    GROUP BY DepartmentID
)
SELECT e.FirstName, e.Salary, d.AvgSal
FROM Employees e
JOIN DeptAvg d ON e.DepartmentID = d.DepartmentID
WHERE e.Salary > d.AvgSal;

WITH DeptAvg AS (
    SELECT DepartmentID, AVG(Salary) AS AvgSal
    FROM Employees
    GROUP BY DepartmentID
)
SELECT e.FirstName, e.Salary, d.AvgSal
FROM Employees e
JOIN DeptAvg d ON e.DepartmentID = d.DepartmentID
WHERE e.Salary > d.AvgSal;

SELECT FirstName, Salary,
  ROW_NUMBER() OVER (ORDER BY Salary DESC) AS RowNum,
  RANK()       OVER (ORDER BY Salary DESC) AS Rnk,
  DENSE_RANK() OVER (ORDER BY Salary DESC) AS DenseRnk
FROM Employees;

SELECT EmployeeID, FirstName, LastName, DepartmentID, Salary,
       ROW_NUMBER() OVER (PARTITION BY DepartmentID ORDER BY Salary DESC) AS `Rank`
FROM Employees;

-- PARTITION BY, running total (slide 46)
SELECT FirstName, DepartmentID, Salary,
  ROW_NUMBER() OVER (PARTITION BY DepartmentID ORDER BY Salary DESC) AS RankInDept,
  SUM(Salary)  OVER (PARTITION BY DepartmentID ORDER BY Salary)      AS RunningTotal
FROM Employees
ORDER BY DepartmentID, Salary;

SELECT EmployeeID, FirstName, DepartmentID, Salary,
       LAG(Salary, 1)  OVER (PARTITION BY DepartmentID ORDER BY Salary) AS PreviousSalary,
       LEAD(Salary, 1) OVER (PARTITION BY DepartmentID ORDER BY Salary) AS NextSalary
FROM Employees;

SELECT CONCAT(FirstName, ' ', LastName)        AS FullName,
       CONCAT_WS(', ', LastName, FirstName)    AS Sortable,
       UPPER(LastName)                         AS Upper_,
       LENGTH(LastName)                        AS Len,
       SUBSTRING(FirstName, 1, 3)              AS First3,
       LPAD(EmployeeID, 5, '0')                AS PaddedID
FROM Employees;

SELECT REPLACE('Hydrabad', 'dra', 'dera'); 

SELECT ROUND(55196.923, 2), TRUNCATE(53000.987, 1), CEIL(45560.2),
       FLOOR(45560.8), MOD(17, 5), ABS(-500), POWER(2, 10);
       
SELECT NOW(), CURDATE();

SELECT FirstName, HireDate,
       YEAR(HireDate)                               AS Yr,
       MONTHNAME(HireDate)                          AS Mon,
       DATEDIFF(CURDATE(), HireDate)                AS DaysEmployed,
       TIMESTAMPDIFF(MONTH, HireDate, CURDATE())    AS MonthsEmployed,
       DATE_ADD(HireDate, INTERVAL 6 MONTH)         AS ProbationEnd,
       DATE_FORMAT(HireDate, '%d-%b-%Y')            AS Pretty
FROM Employees;

DELIMITER //
CREATE FUNCTION fn_SalaryBand(p_salary DECIMAL(10,2))
RETURNS VARCHAR(10)
DETERMINISTIC
BEGIN
    RETURN CASE
        WHEN p_salary < 50000 THEN 'Low'
        WHEN p_salary < 70000 THEN 'Medium'
        ELSE 'High'
    END;
END //
DELIMITER ;

SELECT FirstName, Salary, fn_SalaryBand(Salary) AS Band
FROM Employees WHERE fn_SalaryBand(Salary) = 'High';

CREATE INDEX idx_firstname on Employees (FirstName);
SHOW INDEXES FROM Employees;

CREATE INDEX idx_multi on Employees (FirstName, LastName);

DROP INDEX idx_multi ON Employees;
Select * from employees;

EXPLAIN SELECT * FROM Employees WHERE FirstName = 'Gini';

CREATE OR REPLACE VIEW vw_EmployeeDept AS
SELECT e.EmployeeID, e.FirstName, e.Salary, d.DepartmentName
FROM Employee e
LEFT JOIN Department d ON e.DepartmentID = d.DepartmentID;

SELECT * FROM vw_EmployeeDept WHERE Salary > 40000;

DELIMITER //
CREATE PROCEDURE sp_DeptRaise(
    IN    p_dept  INT, -- Read-only copy from caller to procedure
    OUT   p_count INT, -- Procedure to caller
    INOUT p_pct   DECIMAL(5,2)) -- Both ways: Read, change, and return
BEGIN
  SELECT COUNT(*) INTO p_count
  FROM Employees WHERE DepartmentID = p_dept;
  IF p_count < 3 THEN SET p_pct = p_pct + 2; END IF;
  UPDATE Employees
  SET Salary = Salary * (1 + p_pct / 100)
  WHERE DepartmentID = p_dept;
END //
DELIMITER ;

START TRANSACTION;
SET @pct = 5;
CALL sp_DeptRaise(5, @cnt, @pct);
SELECT @cnt AS Employees, @pct AS AppliedPct;   -- dept 5 has 2 people -> 2, 7.00
ROLLBACK;

DELIMITER //
CREATE TRIGGER trg_emp_before_ins
BEFORE INSERT ON Employees
FOR EACH ROW
BEGIN
  IF NEW.Salary < 0 THEN
    SIGNAL SQLSTATE '45000'
    SET MESSAGE_TEXT = 'Salary cannot be negative';
  END IF;
  SET NEW.FirstName = TRIM(NEW.FirstName);
END //
DELIMITER ;

INSERT INTO Employees (EmployeeID, FirstName, Salary) VALUES (99, 'Test', -1);

CREATE TABLE SalaryAudit (
  AuditID    INT AUTO_INCREMENT PRIMARY KEY,
  EmployeeID INT,
  OldSalary  DECIMAL(10,2),
  NewSalary  DECIMAL(10,2),
  ChangedBy  VARCHAR(100),
  ChangedAt  DATETIME
);

DELIMITER //

CREATE TRIGGER trg_salary_audit2
AFTER UPDATE ON Employees
FOR EACH ROW
BEGIN
    IF OLD.Salary <> NEW.Salary THEN

        INSERT INTO SalaryAudit
        (
            EmployeeID,
            OldSalary,
            NewSalary,
            ChangedBy,
            ChangedAt
        )
        VALUES
        (
            OLD.EmployeeID,
            OLD.Salary,
            NEW.Salary,
            CURRENT_USER(),
            NOW()
        );

    END IF;
END //

DELIMITER ;

UPDATE Employees SET Salary=Salary*1.1;

SELECT * FROM SalaryAudit;