# Day 19 – SQL Fundamentals (MySQL)

## Overview

This assignment covers SQL table creation, data manipulation, filtering, sorting, and safe transaction handling using MySQL.

## Topics Covered

### DDL – Data Definition Language
- CREATE
- ALTER
- DROP
- TRUNCATE

### DML – Data Manipulation Language
- INSERT
- UPDATE
- DELETE

### SQL Data Types
- INT
- VARCHAR
- DECIMAL
- DATE
- DATETIME
- BOOLEAN

### Filtering and Sorting
- WHERE
- IN
- BETWEEN
- LIKE
- IS NULL
- ORDER BY
- LIMIT

### Transactions
- START TRANSACTION
- COMMIT
- ROLLBACK

## Practical – Employee & Department Database

Created a MySQL database named `employee_management`.

### Tables

**Departments**
- dept_id – Primary key
- dept_name – Unique department name
- location – Department location

**Employees**
- emp_id – Primary key
- emp_name – Employee name
- email – Unique email address
- salary – Employee salary
- hire_date – Joining date
- dept_id – Foreign key referencing Departments
- manager_id – Self-referencing foreign key
- is_active – Employee status
- created_at – Record creation timestamp

### Sample Data

- 5 departments.
- 30 employees.
- Employee-to-department foreign-key relationship.
- Self-referencing employee-manager relationship.

### Practical Exercises

Executed 12 SQL filtering and sorting queries covering:
- Salary filtering using WHERE.
- Salary ranges using BETWEEN.
- Department filtering using IN.
- Name searches using LIKE.
- NULL checking.
- Date filtering.
- Sorting with ORDER BY.
- Limiting results with LIMIT.

### Transaction Practice

Demonstrated:
1. Updating salaries inside a transaction.
2. Inspecting the updated records.
3. Using ROLLBACK to undo changes.
4. Performing another update.
5. Using COMMIT to permanently save the change.

## Requirements

- MySQL 8.0 or later.
- MySQL Workbench or another MySQL client.
- Basic SQL knowledge.

## Execution

1. Open MySQL Workbench.
2. Open `sql/employee_management.sql`.
3. Execute the complete script.
4. Verify that five departments and 30 employees were inserted.
5. Execute the 12 filtering and sorting queries.
6. Verify the transaction examples.
7. Capture screenshots of the query results.

## Expected Learning Outcome

Understand how to create and manipulate relational tables, filter and sort records, use SQL data types, and safely modify data using transactions.