-- ==========================================
-- DAY 19: EMPLOYEE MANAGEMENT DATABASE
-- MySQL 8.0+
-- ==========================================

CREATE DATABASE IF NOT EXISTS employee_management;
USE employee_management;

-- Remove existing tables so the script can be rerun
DROP TABLE IF EXISTS Employees;
DROP TABLE IF EXISTS Departments;

-- ==========================================
-- 1. CREATE TABLES (DDL)
-- ==========================================

CREATE TABLE Departments (
                             dept_id INT PRIMARY KEY,
                             dept_name VARCHAR(100) NOT NULL UNIQUE,
                             location VARCHAR(100) NOT NULL
) ENGINE = InnoDB;

CREATE TABLE Employees (
                           emp_id INT PRIMARY KEY,
                           emp_name VARCHAR(100) NOT NULL,
                           email VARCHAR(150) UNIQUE,
                           salary DECIMAL(10, 2) NOT NULL,
                           hire_date DATE NOT NULL,
                           dept_id INT,
                           manager_id INT NULL,
                           is_active BOOLEAN DEFAULT TRUE,
                           created_at DATETIME DEFAULT CURRENT_TIMESTAMP,

                           CONSTRAINT fk_employee_department
                               FOREIGN KEY (dept_id)
                                   REFERENCES Departments(dept_id),

                           CONSTRAINT fk_employee_manager
                               FOREIGN KEY (manager_id)
                                   REFERENCES Employees(emp_id),

                           CONSTRAINT chk_employee_salary
                               CHECK (salary >= 0)
) ENGINE = InnoDB;

-- ==========================================
-- 2. INSERT DEPARTMENTS
-- ==========================================

INSERT INTO Departments (dept_id, dept_name, location)
VALUES
    (1, 'IT', 'Chennai'),
    (2, 'HR', 'Bengaluru'),
    (3, 'Finance', 'Coimbatore'),
    (4, 'Marketing', 'Hyderabad'),
    (5, 'Sales', 'Mumbai');

-- ==========================================
-- 3. INSERT 30 EMPLOYEES
-- ==========================================

INSERT INTO Employees
(emp_id, emp_name, email, salary, hire_date,
 dept_id, manager_id, is_active)
VALUES
    (101, 'Arun', 'arun@company.com', 55000, '2022-01-10', 1, NULL, TRUE),
    (102, 'Anitha', 'anitha@company.com', 48000, '2022-03-15', 1, 101, TRUE),
    (103, 'Bala', 'bala@company.com', 42000, '2023-02-01', 1, 101, TRUE),
    (104, 'Ajay', 'ajay@company.com', 65000, '2021-06-20', 1, 101, TRUE),
    (105, 'Divya', 'divya@company.com', 39000, '2023-07-11', 1, 102, TRUE),
    (106, 'Karthik', 'karthik@company.com', 72000, '2020-05-05', 1, 101, TRUE),

    (107, 'Priya', 'priya@company.com', 45000, '2022-04-12', 2, NULL, TRUE),
    (108, 'Asha', 'asha@company.com', 38000, '2023-01-18', 2, 107, TRUE),
    (109, 'Rahul', 'rahul@company.com', 41000, '2023-05-21', 2, 107, TRUE),
    (110, 'Meena', 'meena@company.com', 52000, '2021-11-09', 2, 107, TRUE),
    (111, 'Anand', 'anand@company.com', 36000, '2024-02-14', 2, 108, TRUE),
    (112, 'Sneha', 'sneha@company.com', 47000, '2022-08-30', 2, 107, FALSE),

    (113, 'Vijay', 'vijay@company.com', 60000, '2021-03-25', 3, NULL, TRUE),
    (114, 'Akhil', 'akhil@company.com', 49000, '2022-09-16', 3, 113, TRUE),
    (115, 'Ramesh', 'ramesh@company.com', 53000, '2022-12-01', 3, 113, TRUE),
    (116, 'Deepa', 'deepa@company.com', 44000, '2023-06-10', 3, 114, TRUE),
    (117, 'Aravind', 'aravind@company.com', 68000, '2020-10-05', 3, 113, TRUE),
    (118, 'Pooja', 'pooja@company.com', 37000, '2024-01-22', 3, 114, FALSE),

    (119, 'Manoj', 'manoj@company.com', 46000, '2022-02-17', 4, NULL, TRUE),
    (120, 'Anjali', 'anjali@company.com', 51000, '2021-07-19', 4, 119, TRUE),
    (121, 'Suresh', 'suresh@company.com', 35000, '2024-03-12', 4, 119, TRUE),
    (122, 'Akash', 'akash@company.com', 43000, '2023-04-28', 4, 120, TRUE),
    (123, 'Neha', 'neha@company.com', 58000, '2021-12-15', 4, 119, TRUE),
    (124, 'Gokul', 'gokul@company.com', 40000, '2023-08-07', 4, 120, FALSE),

    (125, 'Surya', 'surya@company.com', 62000, '2021-01-11', 5, NULL, TRUE),
    (126, 'Abin', 'abin@company.com', 39000, '2023-09-13', 5, 125, TRUE),
    (127, 'Naveen', 'naveen@company.com', 47000, '2022-10-20', 5, 125, TRUE),
    (128, 'Aarthi', 'aarthi@company.com', 54000, '2021-05-14', 5, 125, TRUE),
    (129, 'Ravi', 'ravi@company.com', 36000, '2024-04-02', 5, 126, TRUE),
    (130, 'Kavya', 'kavya@company.com', 50000, '2022-06-23', 5, 127, TRUE);

-- Verify inserted records
SELECT COUNT(*) AS total_departments FROM Departments;
SELECT COUNT(*) AS total_employees FROM Employees;

-- ==========================================
-- 4. TWELVE FILTERING AND SORTING QUESTIONS
-- ==========================================

-- Q1. Display all employees.
SELECT * FROM Employees;

-- Q2. Find employees earning more than 50000.
SELECT emp_id, emp_name, salary
FROM Employees
WHERE salary > 50000;

-- Q3. Find employees whose salary is between
-- 40000 and 55000 (inclusive).
SELECT emp_name, salary
FROM Employees
WHERE salary BETWEEN 40000 AND 55000;

-- Q4. Find employees working in IT, HR or Finance.
SELECT emp_name, dept_id
FROM Employees
WHERE dept_id IN (1, 2, 3);

-- Q5. Find employees whose names start with A.
SELECT emp_name
FROM Employees
WHERE emp_name LIKE 'A%';

-- Q6. Find employees whose names end with a.
SELECT emp_name
FROM Employees
WHERE emp_name LIKE '%a';

-- Q7. Find employees whose names contain 'an'.
SELECT emp_name
FROM Employees
WHERE emp_name LIKE '%an%';

-- Q8. Find employees without a manager.
SELECT emp_name, manager_id
FROM Employees
WHERE manager_id IS NULL;

-- Q9. Find employees hired between 2022 and 2023.
SELECT emp_name, hire_date
FROM Employees
WHERE hire_date BETWEEN '2022-01-01' AND '2023-12-31';

-- Q10. Display active employees, highest salary first.
SELECT emp_name, salary, is_active
FROM Employees
WHERE is_active = TRUE
ORDER BY salary DESC;

-- Q11. Display the five highest-paid employees.
SELECT emp_name, salary
FROM Employees
ORDER BY salary DESC
    LIMIT 5;

-- Q12. Display employees in ascending name order
-- who work in departments 1 or 5.
SELECT emp_name, dept_id
FROM Employees
WHERE dept_id IN (1, 5)
ORDER BY emp_name ASC;

-- ==========================================
-- 5. ADDITIONAL DEPARTMENT FILTER
-- ==========================================

SELECT
    e.emp_name,
    d.dept_name,
    d.location
FROM Employees e
         INNER JOIN Departments d
                    ON e.dept_id = d.dept_id
ORDER BY d.dept_name, e.emp_name;

-- ==========================================
-- 6. INSERT, UPDATE AND DELETE EXAMPLES
-- ==========================================

-- INSERT one employee
INSERT INTO Employees
(emp_id, emp_name, email, salary, hire_date,
 dept_id, manager_id, is_active)
VALUES
    (131, 'Test Employee', 'test@company.com',
     30000, '2026-01-01', 1, 101, TRUE);

-- UPDATE with WHERE
UPDATE Employees
SET salary = 32000
WHERE emp_id = 131;

-- Verify the update
SELECT * FROM Employees WHERE emp_id = 131;

-- DELETE with WHERE
DELETE FROM Employees
WHERE emp_id = 131;

-- Verify the deletion
SELECT * FROM Employees WHERE emp_id = 131;

-- ==========================================
-- 7. SAFE UPDATE USING A TRANSACTION
-- ==========================================

-- First demonstrate ROLLBACK.
START TRANSACTION;

UPDATE Employees
SET salary = salary + 1000
WHERE dept_id = 1;

-- Inspect the changes before deciding.
SELECT emp_id, emp_name, salary
FROM Employees
WHERE dept_id = 1;

-- Undo the update.
ROLLBACK;

-- Verify the original salaries are restored.
SELECT emp_id, emp_name, salary
FROM Employees
WHERE dept_id = 1;

-- Now demonstrate COMMIT.
START TRANSACTION;

UPDATE Employees
SET salary = salary + 500
WHERE emp_id = 103;

-- Inspect before committing.
SELECT emp_id, emp_name, salary
FROM Employees
WHERE emp_id = 103;

COMMIT;

-- Verify the committed change.
SELECT emp_id, emp_name, salary
FROM Employees
WHERE emp_id = 103;

-- ==========================================
-- END OF DAY 19
-- ==========================================