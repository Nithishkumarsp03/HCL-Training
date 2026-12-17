
-- ============================================
-- DAY 22: TRANSACTIONS AND ACID PROPERTIES
-- Bank Transfer Lab - MySQL 8+
-- ============================================

CREATE DATABASE IF NOT EXISTS bank_transaction_db;

USE bank_transaction_db;

-- ============================================
-- 1. ACCOUNT TABLE
-- ============================================

DROP TABLE IF EXISTS accounts;

CREATE TABLE accounts (
                          account_id INT PRIMARY KEY,
                          account_holder VARCHAR(100) NOT NULL,
                          balance DECIMAL(12,2) NOT NULL,
                          CONSTRAINT chk_balance CHECK (balance >= 0)
) ENGINE = InnoDB;

INSERT INTO accounts
(account_id, account_holder, balance)
VALUES
    (101, 'Arun', 10000.00),
    (102, 'Priya', 8000.00),
    (103, 'Rahul', 5000.00);

SELECT * FROM accounts;


-- ============================================
-- 2. BASIC TRANSACTION - COMMIT
-- Transfer 2000 from Arun to Priya
-- ============================================

START TRANSACTION;

UPDATE accounts
SET balance = balance - 2000
WHERE account_id = 101
  AND balance >= 2000;

UPDATE accounts
SET balance = balance + 2000
WHERE account_id = 102;

SELECT * FROM accounts;

COMMIT;

SELECT * FROM accounts;


-- ============================================
-- 3. ROLLBACK - FORCED FAILURE
-- Transfer 3000 from Priya to Rahul
-- Then simulate failure before completion
-- ============================================

START TRANSACTION;

UPDATE accounts
SET balance = balance - 3000
WHERE account_id = 102
  AND balance >= 3000;

-- Check intermediate balance
SELECT * FROM accounts;

-- Simulate a failure:
-- Do not execute the credit operation.
-- Roll back the debit operation.

ROLLBACK;

-- Balances should return to their previous values.
SELECT * FROM accounts;


-- ============================================
-- 4. SAVEPOINT
-- ============================================

START TRANSACTION;

UPDATE accounts
SET balance = balance - 500
WHERE account_id = 101;

SAVEPOINT after_debit;

UPDATE accounts
SET balance = balance + 500
WHERE account_id = 102;

-- Undo only the second update
ROLLBACK TO SAVEPOINT after_debit;

-- Complete the transaction
ROLLBACK;

SELECT * FROM accounts;


-- ============================================
-- 5. AUTO COMMIT
-- ============================================

SELECT @@autocommit;

-- Disable autocommit for this session
SET autocommit = 0;

UPDATE accounts
SET balance = balance + 100
WHERE account_id = 103;

SELECT * FROM accounts;

-- Persist the update
COMMIT;

-- Enable autocommit again
SET autocommit = 1;

SELECT * FROM accounts;


-- ============================================
-- 6. ISOLATION LEVELS
-- ============================================

-- Read Uncommitted
SET SESSION TRANSACTION ISOLATION LEVEL READ UNCOMMITTED;

SELECT @@transaction_isolation;

-- Read Committed
SET SESSION TRANSACTION ISOLATION LEVEL READ COMMITTED;

SELECT @@transaction_isolation;

-- Repeatable Read (MySQL InnoDB default)
SET SESSION TRANSACTION ISOLATION LEVEL REPEATABLE READ;

SELECT @@transaction_isolation;

-- Serializable
SET SESSION TRANSACTION ISOLATION LEVEL SERIALIZABLE;

SELECT @@transaction_isolation;

-- Restore default session isolation
SET SESSION TRANSACTION ISOLATION LEVEL REPEATABLE READ;


-- ============================================
-- 7. TRANSFER WITH VALIDATION
-- Prevent insufficient balance and invalid IDs
-- ============================================

DELIMITER //

DROP PROCEDURE IF EXISTS transfer_money//

CREATE PROCEDURE transfer_money(
    IN p_from_account INT,
    IN p_to_account INT,
    IN p_amount DECIMAL(12,2)
)
BEGIN
    DECLARE v_balance DECIMAL(12,2);
    DECLARE v_account_count INT DEFAULT 0;

    DECLARE EXIT HANDLER FOR SQLEXCEPTION
BEGIN
ROLLBACK;
RESIGNAL;
END;

    IF p_amount IS NULL OR p_amount <= 0 THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Transfer amount must be positive';
END IF;

    IF p_from_account = p_to_account THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Source and destination must differ';
END IF;

START TRANSACTION;

SELECT COUNT(*)
INTO v_account_count
FROM accounts
WHERE account_id IN (p_from_account, p_to_account);

IF v_account_count <> 2 THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Invalid source or destination account';
END IF;

SELECT balance
INTO v_balance
FROM accounts
WHERE account_id = p_from_account
    FOR UPDATE;

IF v_balance < p_amount THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Insufficient account balance';
END IF;

UPDATE accounts
SET balance = balance - p_amount
WHERE account_id = p_from_account;

UPDATE accounts
SET balance = balance + p_amount
WHERE account_id = p_to_account;

COMMIT;
END//

DELIMITER ;

-- Successful transfer
CALL transfer_money(101, 103, 1000.00);

SELECT * FROM accounts;

-- Uncomment to test insufficient balance:
-- CALL transfer_money(101, 102, 999999.00);


-- ============================================
-- 8. LOST UPDATE DEMONSTRATION
-- Run the following steps in TWO MySQL sessions.
-- Reset the balance before starting.
-- ============================================

UPDATE accounts
SET balance = 10000
WHERE account_id = 101;

SELECT * FROM accounts WHERE account_id = 101;

-- SESSION A:
-- START TRANSACTION;
-- SELECT balance FROM accounts WHERE account_id = 101;
-- Result: 10000
--
-- SESSION B:
-- START TRANSACTION;
-- SELECT balance FROM accounts WHERE account_id = 101;
-- Result: 10000
--
-- SESSION A:
-- UPDATE accounts SET balance = 9000 WHERE account_id = 101;
-- COMMIT;
--
-- SESSION B:
-- UPDATE accounts SET balance = 9500 WHERE account_id = 101;
-- COMMIT;
--
-- Final balance becomes 9500.
-- Session B overwrote Session A's update.
-- This demonstrates a lost update.


-- ============================================
-- 9. FIX LOST UPDATE USING SELECT FOR UPDATE
-- Run in TWO MySQL sessions.
-- ============================================

UPDATE accounts
SET balance = 10000
WHERE account_id = 101;

-- SESSION A:
-- START TRANSACTION;
-- SELECT balance
-- FROM accounts
-- WHERE account_id = 101
-- FOR UPDATE;
--
-- UPDATE accounts
-- SET balance = balance - 1000
-- WHERE account_id = 101;
--
-- COMMIT;
--
-- SESSION B:
-- START TRANSACTION;
-- SELECT balance
-- FROM accounts
-- WHERE account_id = 101
-- FOR UPDATE;
--
-- Session B waits until Session A commits.
-- It then reads the latest committed balance.
--
-- UPDATE accounts
-- SET balance = balance - 500
-- WHERE account_id = 101;
--
-- COMMIT;
--
-- Expected final balance: 8500.

SELECT * FROM accounts WHERE account_id = 101;


-- ============================================
-- 10. FINAL ACCOUNT REPORT
-- ============================================

SELECT
    account_id,
    account_holder,
    balance
FROM accounts
ORDER BY account_id;
