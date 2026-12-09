# Day 21 – Database Constraints, Indexes & Views

## Overview

This assignment covers database integrity constraints, foreign-key delete actions, index optimization, EXPLAIN, and reporting views using MySQL.

## Topics Covered

### Database Constraints
- PRIMARY KEY
- FOREIGN KEY
- UNIQUE
- NOT NULL
- CHECK
- DEFAULT

### Foreign-Key Delete Actions
- ON DELETE CASCADE
- ON DELETE SET NULL
- ON DELETE RESTRICT

### Indexes
- B-tree indexes
- Unique indexes
- Composite indexes
- Index column order
- Query optimization using EXPLAIN

### Views
- Creating views
- Querying views
- SQL SECURITY INVOKER
- Views for reporting and limiting exposed columns

## Practical – E-commerce Database Optimization

Used the ecommerce_reporting database created in Day 20.

### 1. Constraints

Added constraints to validate:
- Product prices.
- Order quantities.
- Order item prices.
- Valid order statuses.

Tested primary-key, unique, NOT NULL, foreign-key, and CHECK constraint violations.

Also tested the DEFAULT value for order status.

### 2. Foreign-Key Delete Actions

Created demonstration tables to test:
- CASCADE: Automatically deletes child records.
- SET NULL: Preserves child records and clears the foreign key.
- RESTRICT: Prevents deletion while child records exist.

### 3. Index Optimization

Created a composite index:

`idx_status_order_date`

The index covers status and order_date.

Generated 5,000 sample records and compared EXPLAIN output before and after creating the index.

### 4. Reporting View

Created `customer_revenue_report` to display:
- Customer ID.
- Customer name.
- Completed order count.
- Total completed revenue.

The view avoids exposing customer email addresses.

## Requirements

- MySQL 8.0.16 or later.
- MySQL Workbench.
- Day 20 ecommerce_reporting database.

## Execution

1. Execute the Day 20 SQL script if the database does not exist.
2. Execute `sql/ecommerce_optimization.sql`.
3. Inspect table constraints using SHOW CREATE TABLE.
4. Test invalid INSERT statements individually.
5. Test CASCADE, SET NULL, and RESTRICT.
6. Compare EXPLAIN output before and after indexing.
7. Query the reporting view.

**Note:** The main constraint additions are intended to be run once against the Day 20 schema. The composite-index demo and views can be recreated using the supplied script.

## Expected Learning Outcome

Understand how database constraints maintain integrity, how foreign-key actions affect related records, how indexes improve query access, and how views simplify reporting and restrict exposed columns.