-- ==========================================
-- DAY 20: E-COMMERCE REPORTING DATABASE
-- MySQL 8.0+
-- ==========================================

CREATE DATABASE IF NOT EXISTS ecommerce_reporting;
USE ecommerce_reporting;

-- Drop in dependency order
DROP TABLE IF EXISTS Product_Suppliers;
DROP TABLE IF EXISTS Order_Items;
DROP TABLE IF EXISTS Orders;
DROP TABLE IF EXISTS Products;
DROP TABLE IF EXISTS Categories;
DROP TABLE IF EXISTS Suppliers;
DROP TABLE IF EXISTS Customers;
DROP TABLE IF EXISTS Employees;

-- ==========================================
-- 1. CREATE TABLES
-- ==========================================

CREATE TABLE Customers (
                           customer_id INT PRIMARY KEY,
                           customer_name VARCHAR(100) NOT NULL,
                           email VARCHAR(150) UNIQUE,
                           city VARCHAR(100)
);

CREATE TABLE Categories (
                            category_id INT PRIMARY KEY,
                            category_name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE Suppliers (
                           supplier_id INT PRIMARY KEY,
                           supplier_name VARCHAR(100) NOT NULL,
                           city VARCHAR(100)
);

CREATE TABLE Products (
                          product_id INT PRIMARY KEY,
                          product_name VARCHAR(100) NOT NULL,
                          category_id INT NOT NULL,
                          price DECIMAL(10, 2) NOT NULL,
                          FOREIGN KEY (category_id)
                              REFERENCES Categories(category_id)
);

-- Many-to-many relationship between products and suppliers
CREATE TABLE Product_Suppliers (
                                   product_id INT,
                                   supplier_id INT,
                                   supply_price DECIMAL(10, 2),
                                   PRIMARY KEY (product_id, supplier_id),
                                   FOREIGN KEY (product_id)
                                       REFERENCES Products(product_id),
                                   FOREIGN KEY (supplier_id)
                                       REFERENCES Suppliers(supplier_id)
);

CREATE TABLE Orders (
                        order_id INT PRIMARY KEY,
                        customer_id INT NOT NULL,
                        order_date DATE NOT NULL,
                        status VARCHAR(30) NOT NULL,
                        FOREIGN KEY (customer_id)
                            REFERENCES Customers(customer_id)
);

CREATE TABLE Order_Items (
                             order_item_id INT PRIMARY KEY,
                             order_id INT NOT NULL,
                             product_id INT NOT NULL,
                             quantity INT NOT NULL,
                             unit_price DECIMAL(10, 2) NOT NULL,
                             FOREIGN KEY (order_id)
                                 REFERENCES Orders(order_id),
                             FOREIGN KEY (product_id)
                                 REFERENCES Products(product_id)
);

CREATE TABLE Employees (
                           emp_id INT PRIMARY KEY,
                           emp_name VARCHAR(100) NOT NULL,
                           manager_id INT NULL,
                           department VARCHAR(100),
                           FOREIGN KEY (manager_id)
                               REFERENCES Employees(emp_id)
);

-- ==========================================
-- 2. INSERT CUSTOMERS
-- ==========================================

INSERT INTO Customers VALUES
                          (1, 'Arun', 'arun@mail.com', 'Chennai'),
                          (2, 'Priya', 'priya@mail.com', 'Bengaluru'),
                          (3, 'Rahul', 'rahul@mail.com', 'Coimbatore'),
                          (4, 'Anitha', 'anitha@mail.com', 'Chennai'),
                          (5, 'Karthik', 'karthik@mail.com', 'Mumbai'),
                          (6, 'Meena', 'meena@mail.com', 'Hyderabad'),
                          (7, 'Vijay', 'vijay@mail.com', 'Chennai'),
                          (8, 'Sneha', 'sneha@mail.com', 'Pune'),
                          (9, 'Ravi', 'ravi@mail.com', 'Bengaluru'),
                          (10, 'Divya', 'divya@mail.com', 'Coimbatore');

-- ==========================================
-- 3. INSERT CATEGORIES
-- ==========================================

INSERT INTO Categories VALUES
                           (1, 'Electronics'),
                           (2, 'Mobiles'),
                           (3, 'Furniture'),
                           (4, 'Books'),
                           (5, 'Accessories');

-- ==========================================
-- 4. INSERT SUPPLIERS
-- ==========================================

INSERT INTO Suppliers VALUES
                          (1, 'TechWorld', 'Chennai'),
                          (2, 'DigitalHub', 'Bengaluru'),
                          (3, 'FurniMart', 'Mumbai'),
                          (4, 'BookHouse', 'Coimbatore'),
                          (5, 'GadgetZone', 'Hyderabad'),
                          (6, 'OfficePlus', 'Pune');

-- ==========================================
-- 5. INSERT PRODUCTS
-- ==========================================

INSERT INTO Products VALUES
                         (101, 'Laptop', 1, 60000),
                         (102, 'Monitor', 1, 15000),
                         (103, 'Smartphone', 2, 30000),
                         (104, 'Tablet', 2, 22000),
                         (105, 'Office Chair', 3, 8000),
                         (106, 'Study Table', 3, 12000),
                         (107, 'Java Book', 4, 800),
                         (108, 'SQL Book', 4, 600),
                         (109, 'Keyboard', 5, 1500),
                         (110, 'Mouse', 5, 700),
                         (111, 'Webcam', 1, 3500);

-- ==========================================
-- 6. PRODUCT-SUPPLIER RELATIONSHIPS
-- ==========================================

INSERT INTO Product_Suppliers VALUES
                                  (101, 1, 55000),
                                  (101, 2, 56000),
                                  (102, 1, 13000),
                                  (103, 2, 27000),
                                  (103, 5, 27500),
                                  (104, 5, 19000),
                                  (105, 3, 7000),
                                  (106, 3, 10000),
                                  (107, 4, 500),
                                  (108, 4, 400),
                                  (109, 1, 1100),
                                  (110, 2, 500);

-- Supplier 6 has no products.
-- Product 111 has no supplier.
-- These records help demonstrate FULL OUTER JOIN.

-- ==========================================
-- 7. INSERT ORDERS
-- ==========================================

INSERT INTO Orders VALUES
                       (1001, 1, '2026-01-10', 'Completed'),
                       (1002, 2, '2026-01-12', 'Completed'),
                       (1003, 1, '2026-01-15', 'Completed'),
                       (1004, 3, '2026-01-18', 'Pending'),
                       (1005, 4, '2026-01-20', 'Completed'),
                       (1006, 5, '2026-01-22', 'Completed'),
                       (1007, 6, '2026-01-25', 'Cancelled'),
                       (1008, 7, '2026-01-27', 'Completed'),
                       (1009, 9, '2026-01-29', 'Completed');

-- Customers 8 and 10 have no orders.

-- ==========================================
-- 8. INSERT ORDER ITEMS
-- ==========================================

INSERT INTO Order_Items VALUES
                            (1, 1001, 101, 1, 60000),
                            (2, 1001, 109, 2, 1500),

                            (3, 1002, 103, 1, 30000),
                            (4, 1002, 110, 2, 700),

                            (5, 1003, 102, 2, 15000),
                            (6, 1003, 107, 3, 800),

                            (7, 1004, 104, 1, 22000),
                            (8, 1004, 108, 2, 600),

                            (9, 1005, 105, 2, 8000),
                            (10, 1005, 106, 1, 12000),

                            (11, 1006, 101, 1, 60000),
                            (12, 1006, 103, 1, 30000),

                            (13, 1007, 107, 5, 800),
                            (14, 1008, 109, 3, 1500),
                            (15, 1009, 110, 4, 700);

-- ==========================================
-- 9. INSERT EMPLOYEES
-- ==========================================

INSERT INTO Employees VALUES
                          (1, 'Manager Arun', NULL, 'Management'),
                          (2, 'Priya', 1, 'Sales'),
                          (3, 'Rahul', 1, 'IT'),
                          (4, 'Anitha', 2, 'Sales'),
                          (5, 'Karthik', 2, 'Sales'),
                          (6, 'Meena', 3, 'IT'),
                          (7, 'Vijay', 3, 'IT');

-- ==========================================
-- VERIFY DATA
-- ==========================================

SELECT COUNT(*) AS total_customers FROM Customers;
SELECT COUNT(*) AS total_orders FROM Orders;
SELECT COUNT(*) AS total_products FROM Products;
SELECT COUNT(*) AS total_suppliers FROM Suppliers;
SELECT COUNT(*) AS total_employees FROM Employees;