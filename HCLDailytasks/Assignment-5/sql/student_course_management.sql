
-- ==========================================
-- ASSIGNMENT 5: SQL AND DATABASE
-- Student Course Enrollment Management System
-- Database: PostgreSQL
-- ==========================================

-- 1. CREATE TABLES

CREATE TABLE Student (
                         student_id INT PRIMARY KEY,
                         name VARCHAR(100) NOT NULL,
                         email VARCHAR(150) UNIQUE NOT NULL,
                         department VARCHAR(100),
                         date_of_birth DATE
);

CREATE TABLE Course (
                        course_id INT PRIMARY KEY,
                        course_name VARCHAR(100) NOT NULL,
                        instructor VARCHAR(100),
                        fee DECIMAL(10, 2) NOT NULL
);

CREATE TABLE Enrollment (
                            enrollment_id INT PRIMARY KEY,
                            student_id INT NOT NULL,
                            course_id INT NOT NULL,
                            marks DECIMAL(5, 2),
                            enrollment_date DATE DEFAULT CURRENT_DATE,

                            CONSTRAINT fk_student
                                FOREIGN KEY (student_id)
                                    REFERENCES Student(student_id),

                            CONSTRAINT fk_course
                                FOREIGN KEY (course_id)
                                    REFERENCES Course(course_id),

                            CONSTRAINT unique_student_course
                                UNIQUE (student_id, course_id),

                            CONSTRAINT valid_marks
                                CHECK (marks IS NULL OR (marks >= 0 AND marks <= 100))
);


-- ==========================================
-- 2. INSERT STUDENT RECORDS
-- ==========================================

INSERT INTO Student VALUES
                        (1, 'Arun', 'arun@gmail.com', 'CSE', '2002-05-12'),
                        (2, 'Bala', 'bala@gmail.com', 'ECE', '2001-08-20'),
                        (3, 'Charan', 'charan@gmail.com', 'IT', '2002-01-15'),
                        (4, 'David', 'david@gmail.com', 'CSE', '2001-11-25'),
                        (5, 'Ezhil', 'ezhil@gmail.com', 'EEE', '2002-03-18'),
                        (6, 'Fathima', 'fathima@gmail.com', 'IT', '2001-07-09'),
                        (7, 'Gokul', 'gokul@gmail.com', 'CSE', '2002-09-14'),
                        (8, 'Hari', 'hari@gmail.com', 'ECE', '2001-12-05'),
                        (9, 'Ishaan', 'ishaan@gmail.com', 'IT', '2002-06-22'),
                        (10, 'Jeeva', 'jeeva@gmail.com', 'EEE', '2002-04-10');


-- ==========================================
-- 3. INSERT COURSE RECORDS
-- ==========================================

INSERT INTO Course VALUES
                       (101, 'Java Programming', 'Kumar', 5000),
                       (102, 'Database Management', 'Priya', 4500),
                       (103, 'Web Development', 'Ramesh', 6000),
                       (104, 'Python Programming', 'Divya', 5500),
                       (105, 'Cloud Computing', 'Suresh', 7000);


-- ==========================================
-- 4. INSERT ENROLLMENT RECORDS
-- ==========================================

INSERT INTO Enrollment
(enrollment_id, student_id, course_id, marks, enrollment_date)
VALUES
    (1, 1, 101, 85, '2026-10-01'),
    (2, 1, 102, 90, '2026-10-02'),
    (3, 2, 101, 75, '2026-10-03'),
    (4, 2, 103, 80, '2026-10-04'),
    (5, 3, 102, 65, '2026-10-05'),
    (6, 3, 104, 88, '2026-10-06'),
    (7, 4, 101, 92, '2026-10-07'),
    (8, 4, 103, 70, '2026-10-08'),
    (9, 5, 105, 78, '2026-10-09'),
    (10, 6, 102, 95, '2026-10-10'),
    (11, 6, 104, 82, '2026-10-11'),
    (12, 7, 101, 68, '2026-10-12'),
    (13, 7, 105, 89, '2026-10-13'),
    (14, 8, 103, 76, '2026-10-14'),
    (15, 9, 104, 91, '2026-10-15');


-- ==========================================
-- 5. SELECT QUERIES
-- ==========================================

-- WHERE: Students belonging to CSE department

SELECT *
FROM Student
WHERE department = 'CSE';


-- IN: Students belonging to CSE or IT

SELECT *
FROM Student
WHERE department IN ('CSE', 'IT');


-- BETWEEN: Students born within a date range

SELECT *
FROM Student
WHERE date_of_birth BETWEEN '2002-01-01' AND '2002-12-31';


-- LIKE: Students whose names start with A

SELECT *
FROM Student
WHERE name LIKE 'A%';


-- ==========================================
-- 6. INNER JOIN
-- ==========================================

-- Display students and their enrolled courses

SELECT
    s.student_id,
    s.name AS student_name,
    c.course_name,
    e.marks
FROM Student s
         INNER JOIN Enrollment e
                    ON s.student_id = e.student_id
         INNER JOIN Course c
                    ON e.course_id = c.course_id
ORDER BY s.student_id;


-- ==========================================
-- 7. LEFT JOIN
-- ==========================================

-- Display all students, including those
-- who have not enrolled in any course

SELECT
    s.student_id,
    s.name AS student_name,
    c.course_name,
    e.marks
FROM Student s
         LEFT JOIN Enrollment e
                   ON s.student_id = e.student_id
         LEFT JOIN Course c
                   ON e.course_id = c.course_id
ORDER BY s.student_id;


-- ==========================================
-- 8. GROUP BY, HAVING, COUNT, AVG
-- ==========================================

-- Course-wise enrollment count and average marks

SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS total_students,
    ROUND(AVG(e.marks), 2) AS average_marks
FROM Course c
         INNER JOIN Enrollment e
                    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) >= 2
ORDER BY average_marks DESC;


-- ==========================================
-- 9. TRANSACTION DEMONSTRATION
-- ==========================================

-- Create a separate table for transaction testing

CREATE TABLE Transaction_Demo (
                                  id INT PRIMARY KEY,
                                  description VARCHAR(100)
);


-- ROLLBACK DEMONSTRATION

BEGIN;

INSERT INTO Transaction_Demo
VALUES (1, 'This record will be rolled back');

SELECT * FROM Transaction_Demo;

ROLLBACK;

-- This SELECT should return zero rows

SELECT * FROM Transaction_Demo;


-- COMMIT DEMONSTRATION

BEGIN;

INSERT INTO Transaction_Demo
VALUES (2, 'This record will be committed');

COMMIT;

-- This SELECT should return one row

SELECT * FROM Transaction_Demo;


-- ==========================================
-- 10. FINAL VERIFICATION
-- ==========================================

SELECT COUNT(*) AS total_students FROM Student;

SELECT COUNT(*) AS total_courses FROM Course;

SELECT COUNT(*) AS total_enrollments FROM Enrollment;
