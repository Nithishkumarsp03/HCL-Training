# Day 18 – Database Fundamentals & Normalization

## Overview

This assignment covers relational database fundamentals, table relationships, keys, normalization from 1NF to 3NF, and choosing between RDBMS and NoSQL.

## Topics Covered

- Tables, rows, and columns.
- Primary keys, candidate keys, foreign keys, and composite keys.
- One-to-one, one-to-many, and many-to-many relationships.
- Junction tables.
- First Normal Form (1NF).
- Second Normal Form (2NF).
- Third Normal Form (3NF).
- Insertion, update, and deletion anomalies.
- RDBMS vs NoSQL.

## Practical – Normalisation Workshop

### Problem Statement

A college stores student registrations, courses, faculty details, and fees in a single spreadsheet.

This design creates duplicated data and insertion, update, and deletion anomalies.

### Solution

The flat spreadsheet was analyzed and normalized in three stages.

**1NF**
- Ensured atomic column values.
- Removed repeating groups.
- Assigned a unique registration identifier.

**2NF**
- Separated student information from course and registration information.
- Removed partial dependencies on the logical composite candidate key.

**3NF**
- Created a separate Faculty table.
- Replaced repeated faculty names in Courses with faculty foreign keys.
- Removed the transitive dependency between course and faculty details.

### Final Database Tables

1. Students
2. Faculty
3. Courses
4. Enrollments

### Relationships

- Students to Enrollments: One-to-Many.
- Courses to Enrollments: One-to-Many.
- Faculty to Courses: One-to-Many.
- Students to Courses: Many-to-Many through Enrollments.

## Technologies

- PostgreSQL
- pgAdmin or psql
- Mermaid ER diagrams

## Execution

1. Create a PostgreSQL database named `college_db`.
2. Open the Query Tool in pgAdmin.
3. Execute `sql/college_normalization.sql`.
4. Verify the four final tables.
5. Run the JOIN and course-wise registration report queries.
6. Review the ER diagram in `docs/er-diagram.md`.

## Expected Learning Outcome

Understand how to identify database dependencies, eliminate redundancy, enforce referential integrity, design relational schemas, and choose appropriate database technologies.