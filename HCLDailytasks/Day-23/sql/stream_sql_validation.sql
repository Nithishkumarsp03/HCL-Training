
CREATE DATABASE IF NOT EXISTS ai_validation_db;
USE ai_validation_db;

DROP TABLE IF EXISTS order_items;
DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS products;
DROP TABLE IF EXISTS categories;
DROP TABLE IF EXISTS customers;

CREATE TABLE customers (
                           customer_id INT PRIMARY KEY,
                           customer_name VARCHAR(100) NOT NULL
);

CREATE TABLE categories (
                            category_id INT PRIMARY KEY,
                            category_name VARCHAR(100) NOT NULL
);

CREATE TABLE products (
                          product_id INT PRIMARY KEY,
                          product_name VARCHAR(100) NOT NULL,
                          category_id INT NOT NULL,
                          FOREIGN KEY (category_id) REFERENCES categories(category_id)
);

CREATE TABLE orders (
                        order_id INT PRIMARY KEY,
                        customer_id INT NOT NULL,
                        order_status VARCHAR(20) NOT NULL,
                        FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);

CREATE TABLE order_items (
                             item_id INT PRIMARY KEY,
                             order_id INT NOT NULL,
                             product_id INT NOT NULL,
                             quantity INT NOT NULL,
                             unit_price DECIMAL(10,2) NOT NULL,
                             FOREIGN KEY (order_id) REFERENCES orders(order_id),
                             FOREIGN KEY (product_id) REFERENCES products(product_id)
);

-- Test dataset
INSERT INTO customers VALUES
                          (1, 'Alice'),
                          (2, 'Bob'),
                          (3, 'Cara');

INSERT INTO categories VALUES
                           (1, 'Electronics'),
                           (2, 'Furniture');

INSERT INTO products VALUES
                         (1, 'Laptop', 1),
                         (2, 'Mouse', 1),
                         (3, 'Chair', 2),
                         (4, 'Keyboard', 1);

INSERT INTO orders VALUES
                       (101, 1, 'COMPLETED'),
                       (102, 1, 'PENDING'),
                       (103, 2, 'COMPLETED'),
                       (104, 2, 'COMPLETED'),
                       (105, 3, 'CANCELLED');

INSERT INTO order_items VALUES
                            (1, 101, 1, 1, 1000.00),
                            (2, 101, 2, 2, 25.00),
                            (3, 102, 3, 1, 150.00),
                            (4, 103, 2, 1, 25.00),
                            (5, 103, 4, 2, 75.00),
                            (6, 104, 3, 2, 150.00),
                            (7, 105, 4, 1, 75.00);


-- REPORT 1: Completed order revenue by customer.
SELECT
    c.customer_id,
    c.customer_name,
    COUNT(DISTINCT o.order_id) AS completed_orders,
    SUM(oi.quantity * oi.unit_price) AS total_revenue
FROM customers c
         INNER JOIN orders o
                    ON c.customer_id = o.customer_id
         INNER JOIN order_items oi
                    ON o.order_id = oi.order_id
WHERE o.order_status = 'COMPLETED'
GROUP BY c.customer_id, c.customer_name
ORDER BY c.customer_id;

-- Expected:
-- Alice | 1 order | 1050.00
-- Bob   | 2 orders | 475.00


-- REPORT 2: Completed product sales.
SELECT
    p.product_id,
    p.product_name,
    SUM(oi.quantity) AS units_sold,
    SUM(oi.quantity * oi.unit_price) AS total_revenue
FROM products p
         INNER JOIN order_items oi
                    ON p.product_id = oi.product_id
         INNER JOIN orders o
                    ON oi.order_id = o.order_id
WHERE o.order_status = 'COMPLETED'
GROUP BY p.product_id, p.product_name
ORDER BY p.product_id;

-- Expected:
-- Laptop   | 1 | 1000.00
-- Mouse    | 3 | 75.00
-- Chair    | 2 | 300.00
-- Keyboard | 2 | 150.00


-- REPORT 3: Category revenue greater than 200.
SELECT
    c.category_name,
    SUM(oi.quantity * oi.unit_price) AS total_revenue
FROM categories c
         INNER JOIN products p
                    ON c.category_id = p.category_id
         INNER JOIN order_items oi
                    ON p.product_id = oi.product_id
         INNER JOIN orders o
                    ON oi.order_id = o.order_id
WHERE o.order_status = 'COMPLETED'
GROUP BY c.category_id, c.category_name
HAVING SUM(oi.quantity * oi.unit_price) > 200
ORDER BY total_revenue DESC;

-- Expected:
-- Electronics | 1225.00
-- Furniture   | 300.00


-- Validation: expected row counts.
SELECT
    'Report 1' AS report_name,
    COUNT(*) AS actual_rows
FROM (
         SELECT c.customer_id
         FROM customers c
                  INNER JOIN orders o ON c.customer_id = o.customer_id
                  INNER JOIN order_items oi ON o.order_id = oi.order_id
         WHERE o.order_status = 'COMPLETED'
         GROUP BY c.customer_id
     ) AS report_1

UNION ALL

SELECT
    'Report 2',
    COUNT(*)
FROM (
         SELECT p.product_id
         FROM products p
                  INNER JOIN order_items oi ON p.product_id = oi.product_id
                  INNER JOIN orders o ON oi.order_id = o.order_id
         WHERE o.order_status = 'COMPLETED'
         GROUP BY p.product_id
     ) AS report_2

UNION ALL

SELECT
    'Report 3',
    COUNT(*)
FROM (
         SELECT c.category_id
         FROM categories c
                  INNER JOIN products p ON c.category_id = p.category_id
                  INNER JOIN order_items oi ON p.product_id = oi.product_id
                  INNER JOIN orders o ON oi.order_id = o.order_id
         WHERE o.order_status = 'COMPLETED'
         GROUP BY c.category_id
         HAVING SUM(oi.quantity * oi.unit_price) > 200
     ) AS report_3;

-- Expected row counts: Report 1 = 2, Report 2 = 4, Report 3 = 2.
