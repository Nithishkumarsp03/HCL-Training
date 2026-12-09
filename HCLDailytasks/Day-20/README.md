# Day 20 – SQL Joins & Aggregate Functions

## Overview

This assignment covers SQL joins, aggregate functions, grouping, filtering grouped results, and self joins using a sample e-commerce database.

## Topics Covered

### SQL Joins
- INNER JOIN
- LEFT JOIN
- RIGHT JOIN
- FULL OUTER JOIN emulation using UNION ALL
- SELF JOIN

### Aggregate Functions
- COUNT(*)
- COUNT(column)
- SUM()
- AVG()
- MIN()
- MAX()

### Grouping and Filtering
- GROUP BY
- HAVING
- WHERE vs HAVING

## Practical – E-commerce Reporting Database

Created a MySQL database named `ecommerce_reporting`.

### Tables

1. Customers
2. Orders
3. Order_Items
4. Categories
5. Products
6. Suppliers
7. Product_Suppliers
8. Employees

### Relationships

- Customers to Orders: One-to-Many.
- Orders to Order_Items: One-to-Many.
- Products to Order_Items: One-to-Many.
- Categories to Products: One-to-Many.
- Products to Suppliers: Many-to-Many through Product_Suppliers.
- Employees to Employees: Self-referencing manager relationship.

## Reporting Questions

1. Display orders with customer information using INNER JOIN.
2. Find customers without orders using LEFT JOIN and IS NULL.
3. Display all categories and products using RIGHT JOIN.
4. Calculate category-wise revenue using SUM and GROUP BY.
5. Find categories with average order revenue above a threshold using HAVING.
6. Calculate the number of orders per customer.
7. Display employee-manager relationships using SELF JOIN.
8. Display all products and suppliers using FULL OUTER JOIN emulation.
9. Calculate completed revenue per customer.
10. Compare COUNT(*) and COUNT(column).

## FULL OUTER JOIN in MySQL

MySQL does not directly support FULL OUTER JOIN.

It can be emulated using:
- LEFT JOIN.
- UNION ALL.
- RIGHT-side unmatched row filtering with IS NULL.

## Execution

1. Open MySQL Workbench.
2. Execute `sql/ecommerce_reporting.sql`.
3. Verify the sample records.
4. Execute all ten reporting queries.
5. Inspect the join and aggregate results.
6. Capture screenshots of the query outputs.

## Expected Learning Outcome

Understand how to retrieve related data from multiple tables, identify unmatched records, calculate business reports, group data, filter aggregated results, and use self joins.