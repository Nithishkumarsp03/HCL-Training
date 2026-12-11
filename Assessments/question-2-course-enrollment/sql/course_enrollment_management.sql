
-- =====================================================
-- ONLINE COURSE ENROLLMENT AND ANALYTICS MANAGEMENT
-- Database: MySQL 8.0+
-- =====================================================

CREATE DATABASE IF NOT EXISTS course_enrollment_db;

USE course_enrollment_db;

-- =====================================================
-- 1. DROP EXISTING TABLES (FOR SCRIPT RERUN)
-- =====================================================

DROP VIEW IF EXISTS student_course_payment_view;

DROP TABLE IF EXISTS Payment;
DROP TABLE IF EXISTS Enrollment;
DROP TABLE IF EXISTS Course;
DROP TABLE IF EXISTS Student;

-- =====================================================
-- 2. CREATE STUDENT TABLE
-- =====================================================

CREATE TABLE Student (
                         student_id INT PRIMARY KEY,
                         student_name VARCHAR(100) NOT NULL,
                         department VARCHAR(50) NOT NULL,
                         email VARCHAR(100) UNIQUE NOT NULL,
                         admission_date DATE NOT NULL
) ENGINE = InnoDB;

-- =====================================================
-- 3. CREATE COURSE TABLE
-- =====================================================

CREATE TABLE Course (
                        course_id INT PRIMARY KEY,
                        course_name VARCHAR(100) NOT NULL,
                        category VARCHAR(50) NOT NULL,
                        course_fee DECIMAL(10,2) NOT NULL,

                        CONSTRAINT chk_course_fee
                            CHECK (course_fee >= 0)
) ENGINE = InnoDB;

-- =====================================================
-- 4. CREATE ENROLLMENT TABLE
-- =====================================================

CREATE TABLE Enrollment (
                            enrollment_id INT PRIMARY KEY,
                            student_id INT NOT NULL,
                            course_id INT NOT NULL,
                            enrollment_date DATE NOT NULL,
                            status VARCHAR(20) NOT NULL DEFAULT 'Active',

                            CONSTRAINT fk_enrollment_student
                                FOREIGN KEY (student_id)
                                    REFERENCES Student(student_id),

                            CONSTRAINT fk_enrollment_course
                                FOREIGN KEY (course_id)
                                    REFERENCES Course(course_id),

                            CONSTRAINT chk_enrollment_status
                                CHECK (status IN ('Active', 'Completed', 'Cancelled')),

                            CONSTRAINT uq_student_course
                                UNIQUE (student_id, course_id)
) ENGINE = InnoDB;

-- =====================================================
-- 5. CREATE PAYMENT TABLE
-- =====================================================

CREATE TABLE Payment (
                         payment_id INT PRIMARY KEY,
                         enrollment_id INT NOT NULL UNIQUE,
                         amount DECIMAL(10,2) NOT NULL,
                         payment_date DATE,
                         payment_status VARCHAR(20) NOT NULL DEFAULT 'Pending',

                         CONSTRAINT fk_payment_enrollment
                             FOREIGN KEY (enrollment_id)
                                 REFERENCES Enrollment(enrollment_id),

                         CONSTRAINT chk_payment_amount
                             CHECK (amount >= 0),

                         CONSTRAINT chk_payment_status
                             CHECK (
                                 payment_status IN ('Success', 'Pending', 'Failed')
                                 )
) ENGINE = InnoDB;

-- =====================================================
-- 6. INSERT STUDENT RECORDS (10 RECORDS)
-- =====================================================

INSERT INTO Student
(student_id, student_name, department, email, admission_date)
VALUES
    (101, 'Arun', 'CSE', 'arun@gmail.com', '2025-06-10'),
    (102, 'Priya', 'ECE', 'priya@gmail.com', '2025-06-12'),
    (103, 'Rahul', 'IT', 'rahul@gmail.com', '2025-06-15'),
    (104, 'Sneha', 'CSE', 'sneha@gmail.com', '2025-06-18'),
    (105, 'Karthik', 'EEE', 'karthik@gmail.com', '2025-06-20'),
    (106, 'Divya', 'IT', 'divya@gmail.com', '2025-06-22'),
    (107, 'Vijay', 'ECE', 'vijay@gmail.com', '2025-06-25'),
    (108, 'Meena', 'CSE', 'meena@gmail.com', '2025-06-28'),
    (109, 'Ajay', 'EEE', 'ajay@gmail.com', '2025-07-01'),
    (110, 'Nisha', 'IT', 'nisha@gmail.com', '2025-07-05');

-- =====================================================
-- 7. INSERT COURSE RECORDS (5 RECORDS)
-- =====================================================

INSERT INTO Course
(course_id, course_name, category, course_fee)
VALUES
    (201, 'Java Programming', 'Programming', 15000.00),
    (202, 'Python Development', 'Programming', 12000.00),
    (203, 'Database Management', 'Database', 8000.00),
    (204, 'Web Development', 'Development', 18000.00),
    (205, 'Cloud Computing', 'Cloud', 22000.00);

-- =====================================================
-- 8. INSERT ENROLLMENT RECORDS (15 RECORDS)
-- =====================================================

INSERT INTO Enrollment
(enrollment_id, student_id, course_id, enrollment_date, status)
VALUES
    (301, 101, 201, '2025-07-10', 'Active'),
    (302, 102, 201, '2025-07-11', 'Completed'),
    (303, 103, 201, '2025-07-12', 'Active'),
    (304, 104, 201, '2025-07-13', 'Completed'),
    (305, 105, 201, '2025-07-14', 'Active'),

    (306, 101, 202, '2025-07-15', 'Active'),
    (307, 102, 202, '2025-07-16', 'Completed'),
    (308, 106, 202, '2025-07-17', 'Active'),
    (309, 107, 202, '2025-07-18', 'Active'),

    (310, 103, 203, '2025-07-19', 'Completed'),
    (311, 104, 203, '2025-07-20', 'Active'),
    (312, 108, 203, '2025-07-21', 'Active'),

    (313, 105, 204, '2025-07-22', 'Active'),
    (314, 106, 204, '2025-07-23', 'Completed'),

    (315, 109, 205, '2025-07-24', 'Active');

-- =====================================================
-- 9. INSERT PAYMENT RECORDS (15 RECORDS)
-- =====================================================

INSERT INTO Payment
(payment_id, enrollment_id, amount, payment_date, payment_status)
VALUES
    (401, 301, 15000.00, '2025-07-10', 'Success'),
    (402, 302, 15000.00, '2025-07-11', 'Success'),
    (403, 303, 15000.00, NULL, 'Pending'),
    (404, 304, 15000.00, '2025-07-13', 'Success'),
    (405, 305, 15000.00, '2025-07-14', 'Failed'),

    (406, 306, 12000.00, '2025-07-15', 'Success'),
    (407, 307, 12000.00, '2025-07-16', 'Success'),
    (408, 308, 12000.00, NULL, 'Pending'),
    (409, 309, 12000.00, '2025-07-18', 'Failed'),

    (410, 310, 8000.00, '2025-07-19', 'Success'),
    (411, 311, 8000.00, NULL, 'Pending'),
    (412, 312, 8000.00, '2025-07-21', 'Success'),

    (413, 313, 18000.00, '2025-07-22', 'Success'),
    (414, 314, 18000.00, '2025-07-23', 'Success'),

    (415, 315, 22000.00, NULL, 'Pending');

-- =====================================================
-- 10. BASIC SELECT QUERIES
-- =====================================================

-- Display all students
SELECT * FROM Student;

-- Display all courses
SELECT * FROM Course;

-- Display all enrollments
SELECT * FROM Enrollment;

-- Display all payments
SELECT * FROM Payment;

-- =====================================================
-- 11. WHERE: STUDENTS BY DEPARTMENT
-- =====================================================

SELECT *
FROM Student
WHERE department = 'CSE';

-- =====================================================
-- 12. BETWEEN: COURSES WITH FEES 5000 TO 20000
-- =====================================================

SELECT *
FROM Course
WHERE course_fee BETWEEN 5000 AND 20000;

-- =====================================================
-- 13. INNER JOIN: STUDENTS ENROLLED IN MULTIPLE COURSES
-- =====================================================

SELECT
    s.student_id,
    s.student_name,
    COUNT(e.enrollment_id) AS total_courses
FROM Student s
         INNER JOIN Enrollment e
                    ON s.student_id = e.student_id
GROUP BY s.student_id, s.student_name
HAVING COUNT(e.enrollment_id) > 1;

-- =====================================================
-- 14. LEFT JOIN: ALL STUDENTS INCLUDING NON-ENROLLED
-- =====================================================

SELECT
    s.student_id,
    s.student_name,
    e.enrollment_id,
    e.status AS enrollment_status
FROM Student s
         LEFT JOIN Enrollment e
                   ON s.student_id = e.student_id
ORDER BY s.student_id;

-- =====================================================
-- 15. GROUP BY: COURSE-WISE ENROLLMENT REPORT
-- =====================================================

SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
         LEFT JOIN Enrollment e
                   ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
ORDER BY total_enrollments DESC;

-- =====================================================
-- 16. HAVING: COURSES WITH MORE THAN 3 ENROLLMENTS
-- =====================================================

SELECT
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
         INNER JOIN Enrollment e
                    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) > 3;

-- =====================================================
-- 17. SUM: TOTAL SUCCESSFUL PAYMENT REVENUE
-- =====================================================

SELECT
    SUM(amount) AS total_revenue
FROM Payment
WHERE payment_status = 'Success';

-- =====================================================
-- 18. CREATE VIEW
-- =====================================================

CREATE VIEW student_course_payment_view AS
SELECT
    s.student_name,
    c.course_name,
    e.enrollment_date,
    p.payment_status
FROM Student s
         INNER JOIN Enrollment e
                    ON s.student_id = e.student_id
         INNER JOIN Course c
                    ON e.course_id = c.course_id
         INNER JOIN Payment p
                    ON e.enrollment_id = p.enrollment_id;

-- Retrieve data from the view
SELECT * FROM student_course_payment_view;

-- =====================================================
-- 19. CREATE INDEX
-- =====================================================

CREATE INDEX idx_enrollment_student
    ON Enrollment(student_id);

-- Verify index
SHOW INDEX FROM Enrollment;

-- Use indexed column in search
SELECT *
FROM Enrollment
WHERE student_id = 101;

-- View query execution plan
EXPLAIN
SELECT *
FROM Enrollment
WHERE student_id = 101;

-- =====================================================
-- 20. STUDENTS WITH INCOMPLETE PAYMENTS
-- =====================================================

SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    e.enrollment_id,
    p.amount,
    p.payment_status
FROM Student s
         INNER JOIN Enrollment e
                    ON s.student_id = e.student_id
         INNER JOIN Course c
                    ON e.course_id = c.course_id
         LEFT JOIN Payment p
                   ON e.enrollment_id = p.enrollment_id
WHERE p.payment_id IS NULL
   OR p.payment_status <> 'Success';

-- =====================================================
-- 21. TRANSACTION: ROLLBACK DEMONSTRATION
-- =====================================================

CREATE TABLE IF NOT EXISTS Transaction_Demo (
                                                transaction_id INT PRIMARY KEY,
                                                description VARCHAR(100)
    ) ENGINE = InnoDB;

DELETE FROM Transaction_Demo;

START TRANSACTION;

INSERT INTO Transaction_Demo
VALUES (1, 'This record will be rolled back');

SELECT * FROM Transaction_Demo;

ROLLBACK;

-- The inserted record should no longer exist
SELECT * FROM Transaction_Demo;

-- =====================================================
-- 22. TRANSACTION: COMMIT DEMONSTRATION
-- =====================================================

START TRANSACTION;

INSERT INTO Transaction_Demo
VALUES (2, 'This record will be committed');

SELECT * FROM Transaction_Demo;

COMMIT;

-- The committed record remains available
SELECT * FROM Transaction_Demo;

-- =====================================================
-- 23. FINAL VERIFICATION
-- =====================================================

SELECT COUNT(*) AS total_students FROM Student;
SELECT COUNT(*) AS total_courses FROM Course;
SELECT COUNT(*) AS total_enrollments FROM Enrollment;
SELECT COUNT(*) AS total_payments FROM Payment;

SELECT
    payment_status,
    COUNT(*) AS payment_count,
    SUM(amount) AS payment_amount
FROM Payment
GROUP BY payment_status;
