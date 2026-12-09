-- ==========================================
-- DAY 21: CONSTRAINTS, INDEXES AND VIEWS
-- MySQL 8.0.16+
-- ==========================================

USE ecommerce_reporting;

-- ==========================================
-- 1. ADD CHECK CONSTRAINTS
-- ==========================================

-- Product price must be positive.
ALTER TABLE Products
    ADD CONSTRAINT chk_product_price
        CHECK (price > 0);

-- Order quantity must be positive.
ALTER TABLE Order_Items
    ADD CONSTRAINT chk_order_quantity
        CHECK (quantity > 0);

-- Unit price cannot be negative.
ALTER TABLE Order_Items
    ADD CONSTRAINT chk_order_unit_price
        CHECK (unit_price >= 0);

-- Order status must be valid.
ALTER TABLE Orders
    ADD CONSTRAINT chk_order_status
        CHECK (status IN ('Completed', 'Pending', 'Cancelled'));

-- ==========================================
-- 2. DEFAULT CONSTRAINT
-- ==========================================

ALTER TABLE Orders
    MODIFY status VARCHAR(30)
    NOT NULL DEFAULT 'Pending';

-- ==========================================
-- 3. REVIEW EXISTING CONSTRAINTS
-- ==========================================

-- Primary keys, unique constraints and foreign keys
-- were created in the Day 20 database.

SHOW CREATE TABLE Customers;
SHOW CREATE TABLE Products;
SHOW CREATE TABLE Orders;
SHOW CREATE TABLE Order_Items;
SHOW CREATE TABLE Product_Suppliers;

-- List indexes on existing tables.
SHOW INDEX FROM Customers;
SHOW INDEX FROM Orders;
SHOW INDEX FROM Products;