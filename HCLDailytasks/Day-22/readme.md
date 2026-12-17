# Day 22 – SQL Transactions and ACID Properties

## Technologies
- MySQL 8+
- MySQL Workbench
- InnoDB Storage Engine

## Implementation

Implemented a Bank Transfer Management Lab using MySQL transactions.

### 1. Database Setup
Created `bank_transaction_db` with an `accounts` table containing:
- account_id
- account_holder
- balance

Added a CHECK constraint to prevent negative balances.

### 2. COMMIT
- Started a transaction using `START TRANSACTION`.
- Debited money from the source account.
- Credited money to the destination account.
- Used `COMMIT` to permanently save both changes.

### 3. ROLLBACK
- Started a transaction.
- Debited the source account.
- Simulated a failure before crediting the destination.
- Used `ROLLBACK` to undo the debit.

### 4. SAVEPOINT
- Created a savepoint after the first update.
- Executed another update.
- Used `ROLLBACK TO SAVEPOINT` to undo only the subsequent update.

### 5. AUTOCOMMIT
- Checked the current autocommit setting.
- Disabled autocommit.
- Executed an update.
- Used `COMMIT` to save the changes.
- Enabled autocommit again.

### 6. Isolation Levels
Implemented and inspected the following MySQL transaction isolation levels:

- READ UNCOMMITTED
- READ COMMITTED
- REPEATABLE READ
- SERIALIZABLE

### 7. Bank Transfer Procedure
Created a stored procedure named `transfer_money`.

Implemented:
- Positive transfer amount validation.
- Source and destination account validation.
- Insufficient balance validation.
- Row locking using `SELECT ... FOR UPDATE`.
- Automatic rollback when an SQL exception occurs.

### 8. Lost Update Demonstration
Used two separate MySQL sessions to demonstrate a lost update.

Both sessions read the same account balance and perform updates. The later update overwrites the earlier update.

### 9. Lost Update Prevention
Used `SELECT ... FOR UPDATE` to lock the account row.

The second session waits until the first transaction commits. It then reads the latest balance and performs its update.

## Running the Project

1. Open MySQL Workbench.
2. Connect to your MySQL server.
3. Open `sql/bank_transfer_lab.sql`.
4. Execute the script.
5. Verify the account records using:

```sql
USE bank_transaction_db;

SELECT * FROM accounts;
```

### Two-Session Testing

Open two separate MySQL Workbench connections to the same database.

Follow the SESSION A and SESSION B instructions in the SQL script to demonstrate:

1. Lost update without locking.
2. Lost update prevention using `SELECT ... FOR UPDATE`.

Execute the statements in the specified order. Do not execute the commented session instructions as one script.

## Expected Learning Outcomes

- Understanding ACID properties.
- Using COMMIT and ROLLBACK.
- Managing transactions with SAVEPOINT.
- Understanding autocommit.
- Identifying transaction isolation levels.
- Demonstrating concurrent transaction problems.
- Preventing lost updates using row-level locking.