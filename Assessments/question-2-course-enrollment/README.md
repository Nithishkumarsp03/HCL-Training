# Online Course Enrollment and Analytics Management System

## 1. Project Structure

```text
question-2-course-enrollment/
├── sql/
│   └── course_enrollment_management.sql
├── README.md
└── tasks.md
```

## 2. Database Configuration

- **Database:** `course_enrollment_db`
- **Database Engine:** MySQL 8.0+
- **Storage Engine:** InnoDB
- **Tables:** Student, Course, Enrollment, Payment

## 3. Table Implementation

### Student

Created the Student table with:

- `student_id` as PRIMARY KEY.
- `student_name` and `department` as NOT NULL.
- `email` as UNIQUE and NOT NULL.
- `admission_date` as DATE.

### Course

Created the Course table with:

- `course_id` as PRIMARY KEY.
- `course_name` and `category` as NOT NULL.
- `course_fee` as DECIMAL(10,2).
- CHECK constraint to prevent negative course fees.

### Enrollment

Created the Enrollment table with:

- `enrollment_id` as PRIMARY KEY.
- `student_id` as FOREIGN KEY referencing Student.
- `course_id` as FOREIGN KEY referencing Course.
- `status` with a default value of Active.
- CHECK constraint for valid enrollment statuses.
- UNIQUE constraint on `(student_id, course_id)`.

### Payment

Created the Payment table with:

- `payment_id` as PRIMARY KEY.
- `enrollment_id` as FOREIGN KEY referencing Enrollment.
- UNIQUE constraint on `enrollment_id`.
- `amount` as DECIMAL(10,2).
- CHECK constraints for valid amounts and payment statuses.

## 4. Sample Data Insertion

Inserted the following sample records:

| Table | Number of records |
|---|---:|
| Student | 10 |
| Course | 5 |
| Enrollment | 15 |
| Payment | 15 |

The sample data includes successful, pending, and failed payments. One student has no enrollment to demonstrate LEFT JOIN.

## 5. SQL Queries Implemented

| Query | SQL feature | Implementation |
|---|---|---|
| 1 | SELECT | Retrieve all table records. |
| 2 | WHERE | Filter students by department. |
| 3 | BETWEEN | Retrieve courses within a fee range. |
| 4 | INNER JOIN | Find students enrolled in multiple courses. |
| 5 | LEFT JOIN | Display all students, including non-enrolled students. |
| 6 | GROUP BY | Generate course-wise enrollment counts. |
| 7 | HAVING | Filter courses with more than three enrollments. |
| 8 | SUM | Calculate successful payment revenue. |
| 9 | VIEW | Combine student, course, enrollment, and payment details. |
| 10 | INDEX | Optimize enrollment searches by student ID. |
| 11 | EXPLAIN | Inspect query execution plans. |
| 12 | Transaction | Demonstrate COMMIT and ROLLBACK. |
| 13 | LEFT JOIN | Identify incomplete or missing payments. |

## 6. View Implementation

Created `student_course_payment_view` using INNER JOIN across four tables.

The view displays:

- Student name.
- Course name.
- Enrollment date.
- Payment status.

Retrieve the report using:

```sql
SELECT * FROM student_course_payment_view;
```

## 7. Index Implementation

Created an index on the enrollment table:

```sql
CREATE INDEX idx_enrollment_student
ON Enrollment(student_id);
```

Verified the index using:

```sql
SHOW INDEX FROM Enrollment;
```

Used EXPLAIN to inspect the execution plan for student enrollment searches.

## 8. Transaction Implementation

Used a separate `Transaction_Demo` table to demonstrate transaction behavior.

### ROLLBACK

```sql
START TRANSACTION;

INSERT INTO Transaction_Demo
VALUES (1, 'Rollback example');

ROLLBACK;
```

The inserted record is cancelled.

### COMMIT

```sql
START TRANSACTION;

INSERT INTO Transaction_Demo
VALUES (2, 'Commit example');

COMMIT;
```

The inserted record is permanently saved.

## 9. Incomplete Payment Query

Used INNER JOIN to retrieve enrolled students and their course details, and LEFT JOIN to include enrollment records without a payment.

The query identifies:

- Pending payments.
- Failed payments.
- Enrollments without payment records.

## 10. Execution Instructions

### Step 1: Open MySQL

Use MySQL Workbench, MySQL command line, or another MySQL client.

### Step 2: Open the SQL script

Open:

`sql/course_enrollment_management.sql`

### Step 3: Execute the complete script

Execute the SQL statements in order.

### Step 4: Verify the database

```sql
USE course_enrollment_db;

SELECT COUNT(*) FROM Student;
SELECT COUNT(*) FROM Course;
SELECT COUNT(*) FROM Enrollment;
SELECT COUNT(*) FROM Payment;
```

Expected counts:

```text
Student     : 10
Course      : 5
Enrollment  : 15
Payment     : 15
```

## 11. Conclusion

Implemented the course enrollment database using relational tables, primary and foreign keys, unique and check constraints, SQL joins, aggregate functions, views, indexes, and transactions. The application also generates enrollment and payment analytics using SQL queries.