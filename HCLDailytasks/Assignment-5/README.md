# Assignment 5 – SQL and Database

## Student Details
- **Name:** Your Name
- **Register Number:** Your Register Number
- **Course:** HCLTech GET
- **Assignment:** 5

## Problem Statement
Design and implement a relational database for managing students, courses, and enrollments. Perform SQL queries using filtering, joins, grouping, aggregate functions, and transaction management.

## Approach
1. Designed Student, Course, and Enrollment tables.
2. Defined primary keys and foreign-key relationships.
3. Inserted 10 student records, 5 course records, and 15 enrollment records.
4. Practiced SELECT queries using WHERE, IN, BETWEEN, and LIKE.
5. Implemented INNER JOIN and LEFT JOIN.
6. Generated a course-wise report using GROUP BY, HAVING, COUNT, and AVG.
7. Demonstrated transaction management using COMMIT and ROLLBACK.
8. Documented database normalization and referential integrity.

## Implementation

**Database:** PostgreSQL

**Tables:**
- Student
- Course
- Enrollment

**SQL File:** `sql/student_course_management.sql`

**Schema Diagram:** `docs/schema-diagram.md`

## Expected Output

| Table | Record Count |
|---|---:|
| Student | 10 |
| Course | 5 |
| Enrollment | 15 |

### Course-wise Report

| Course | Students | Average Marks |
|---|---:|---:|
| Java Programming | 4 | 80.00 |
| Database Management | 3 | 83.33 |
| Web Development | 3 | 75.33 |
| Python Programming | 3 | 87.00 |
| Cloud Computing | 2 | 83.50 |

## Normalization

- **1NF:** Each column contains atomic values, and every row has a unique key.
- **2NF:** Non-key attributes depend on the entire primary key.
- **3NF:** Non-key attributes do not depend on other non-key attributes.

The Student, Course, and Enrollment tables are separated to reduce redundancy and maintain data consistency.

## Transaction Management

**COMMIT:** Permanently saves the changes made during a transaction.

**ROLLBACK:** Reverses uncommitted changes.

The assignment demonstrates both operations using a separate Transaction_Demo table.

## Output and Test Evidence

Attach screenshots showing:
1. Database tables and their relationships.
2. Student and Course records.
3. WHERE, IN, BETWEEN, and LIKE query outputs.
4. INNER JOIN and LEFT JOIN results.
5. Course-wise aggregate report.
6. ROLLBACK result showing zero records.
7. COMMIT result showing one record.

## Learning Reflection

Through this assignment, I learned relational database design, primary and foreign keys, SQL filtering, joins, aggregate functions, and normalization. I also understood how transactions maintain data consistency using COMMIT and ROLLBACK.