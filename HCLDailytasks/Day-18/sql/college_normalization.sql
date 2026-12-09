-- ==========================================
-- DAY 18: COLLEGE DATABASE NORMALIZATION
-- PostgreSQL
-- ==========================================

-- Clean up old tables for repeatable execution
DROP TABLE IF EXISTS Enrollments;
DROP TABLE IF EXISTS Courses;
DROP TABLE IF EXISTS Faculty;
DROP TABLE IF EXISTS Students;
DROP TABLE IF EXISTS college_registrations_flat;

-- ==========================================
-- STEP 1: ORIGINAL FLAT TABLE
-- ==========================================

CREATE TABLE college_registrations_flat (
                                            registration_id INT PRIMARY KEY,
                                            student_name VARCHAR(100),
                                            course_name VARCHAR(100),
                                            faculty_name VARCHAR(100),
                                            fee NUMERIC(10, 2)
);

INSERT INTO college_registrations_flat
VALUES
    (101, 'Arun',  'Java',   'Kumar', 5000),
    (102, 'Priya', 'Java',   'Kumar', 5000),
    (103, 'Arun',  'SQL',    'Meena', 4000),
    (104, 'Ravi',  'SQL',    'Meena', 4000),
    (105, 'Priya', 'Python', 'Kumar', 6000);

SELECT * FROM college_registrations_flat;

-- ==========================================
-- STEP 2: FIRST NORMAL FORM (1NF)
-- ==========================================

-- Each row has one student-course registration.
-- Each column contains one atomic value.
-- registration_id uniquely identifies each row.

-- The original table satisfies 1NF.

-- ==========================================
-- STEP 3: SECOND NORMAL FORM (2NF)
-- ==========================================

-- Separate student, course and registration data.
-- Remove partial dependencies from the logical
-- composite candidate key (student_id, course_id).

CREATE TABLE Students (
                          student_id INT PRIMARY KEY,
                          student_name VARCHAR(100) NOT NULL,
                          email VARCHAR(150) UNIQUE
);

CREATE TABLE Courses (
                         course_id INT PRIMARY KEY,
                         course_name VARCHAR(100) NOT NULL,
                         faculty_name VARCHAR(100) NOT NULL,
                         fee NUMERIC(10, 2) NOT NULL CHECK (fee >= 0)
);

CREATE TABLE Enrollments (
                             student_id INT NOT NULL,
                             course_id INT NOT NULL,
                             registration_id INT UNIQUE NOT NULL,

                             PRIMARY KEY (student_id, course_id),

                             FOREIGN KEY (student_id)
                                 REFERENCES Students(student_id),

                             FOREIGN KEY (course_id)
                                 REFERENCES Courses(course_id)
);

-- ==========================================
-- STEP 4: THIRD NORMAL FORM (3NF)
-- ==========================================

-- Faculty details are separated because:
-- course_id -> faculty_id -> faculty_name

DROP TABLE Enrollments;
DROP TABLE Courses;

CREATE TABLE Faculty (
                         faculty_id INT PRIMARY KEY,
                         faculty_name VARCHAR(100) NOT NULL
);

CREATE TABLE Courses (
                         course_id INT PRIMARY KEY,
                         course_name VARCHAR(100) NOT NULL,
                         faculty_id INT NOT NULL,
                         fee NUMERIC(10, 2) NOT NULL CHECK (fee >= 0),

                         FOREIGN KEY (faculty_id)
                             REFERENCES Faculty(faculty_id)
);

CREATE TABLE Enrollments (
                             registration_id INT PRIMARY KEY,
                             student_id INT NOT NULL,
                             course_id INT NOT NULL,
                             registered_on DATE DEFAULT CURRENT_DATE,

                             UNIQUE (student_id, course_id),

                             FOREIGN KEY (student_id)
                                 REFERENCES Students(student_id),

                             FOREIGN KEY (course_id)
                                 REFERENCES Courses(course_id)
);

-- ==========================================
-- INSERT FINAL 3NF DATA
-- ==========================================

INSERT INTO Students
VALUES
    (1, 'Arun',  'arun@example.com'),
    (2, 'Priya', 'priya@example.com'),
    (3, 'Ravi',  'ravi@example.com');

INSERT INTO Faculty
VALUES
    (1, 'Kumar'),
    (2, 'Meena');

INSERT INTO Courses
VALUES
    (101, 'Java',   1, 5000),
    (102, 'SQL',    2, 4000),
    (103, 'Python', 1, 6000);

INSERT INTO Enrollments
(registration_id, student_id, course_id)
VALUES
    (101, 1, 101),
    (102, 2, 101),
    (103, 1, 102),
    (104, 3, 102),
    (105, 2, 103);

-- ==========================================
-- VERIFY THE FINAL DESIGN
-- ==========================================

SELECT * FROM Students;
SELECT * FROM Faculty;
SELECT * FROM Courses;
SELECT * FROM Enrollments;

-- ==========================================
-- JOIN ALL TABLES
-- ==========================================

SELECT
    e.registration_id,
    s.student_name,
    c.course_name,
    f.faculty_name,
    c.fee,
    e.registered_on
FROM Enrollments e
         INNER JOIN Students s
                    ON e.student_id = s.student_id
         INNER JOIN Courses c
                    ON e.course_id = c.course_id
         INNER JOIN Faculty f
                    ON c.faculty_id = f.faculty_id
ORDER BY e.registration_id;

-- ==========================================
-- COURSE-WISE REGISTRATION REPORT
-- ==========================================

SELECT
    c.course_name,
    f.faculty_name,
    COUNT(e.registration_id) AS total_students,
    c.fee
FROM Courses c
         INNER JOIN Faculty f
                    ON c.faculty_id = f.faculty_id
         LEFT JOIN Enrollments e
                   ON c.course_id = e.course_id
GROUP BY
    c.course_id,
    c.course_name,
    f.faculty_name,
    c.fee
ORDER BY c.course_id;