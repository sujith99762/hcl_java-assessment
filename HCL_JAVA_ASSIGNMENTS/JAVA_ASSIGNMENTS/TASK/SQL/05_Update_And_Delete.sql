/*
Question: CRUD - UPDATE and DELETE

Scenario:
A bank stores savings account details. Perform the
following changes safely using WHERE.

Requirements:
1. Update the balance of one account (deposit).
2. Update more than one column at once.
3. Increase interest rate for all SENIOR accounts.
4. Update using a calculation (withdraw with a balance check).
5. Delete accounts that are CLOSED.
6. Delete using multiple conditions.
7. Show the difference between DELETE, TRUNCATE and DROP.
8. Use a transaction with ROLLBACK to undo a wrong update.

IMPORTANT: UPDATE / DELETE without WHERE changes EVERY row.
*/

CREATE DATABASE IF NOT EXISTS hcl_bank;
USE hcl_bank;

DROP TABLE IF EXISTS savings_account;

CREATE TABLE savings_account (
    acc_no         INT PRIMARY KEY,
    holder_name    VARCHAR(50),
    branch         VARCHAR(30),
    acc_type       VARCHAR(10),          -- REGULAR / SENIOR / STUDENT
    balance        DECIMAL(12,2),
    interest_rate  DECIMAL(4,2),
    status         VARCHAR(10)           -- ACTIVE / DORMANT / CLOSED
);

INSERT INTO savings_account VALUES
(1001, 'Rahul Varma',   'Guntur',     'STUDENT', 2500.00,  3.00, 'ACTIVE'),
(1002, 'Lakshmi Devi',  'Vijayawada', 'SENIOR',  85000.00, 3.50, 'ACTIVE'),
(1003, 'Arjun Reddy',   'Guntur',     'REGULAR', 0.00,     3.00, 'CLOSED'),
(1004, 'Sneha Rao',     'Amaravati',  'REGULAR', 15400.00, 3.00, 'DORMANT'),
(1005, 'Venkat Rao',    'Guntur',     'SENIOR',  120000.00,3.50, 'ACTIVE'),
(1006, 'Kiran Kumar',   'Amaravati',  'STUDENT', 150.00,   3.00, 'DORMANT');

SELECT * FROM savings_account;

-- 1. Deposit Rs.5000 into one account
UPDATE savings_account
SET balance = balance + 5000
WHERE acc_no = 1001;

-- 2. Multiple columns
UPDATE savings_account
SET status = 'ACTIVE', branch = 'Guntur'
WHERE acc_no = 1004;

-- 3. All senior citizen accounts get +0.25%
UPDATE savings_account
SET interest_rate = interest_rate + 0.25
WHERE acc_type = 'SENIOR';

-- 4. Withdraw Rs.10000 only if there is enough balance
UPDATE savings_account
SET balance = balance - 10000
WHERE acc_no = 1002 AND balance >= 10000;

SELECT * FROM savings_account;

-- 5. Remove closed accounts
DELETE FROM savings_account
WHERE status = 'CLOSED';

-- 6. Remove dormant student accounts with less than Rs.500
DELETE FROM savings_account
WHERE status = 'DORMANT' AND acc_type = 'STUDENT' AND balance < 500;

SELECT * FROM savings_account;

-- 8. Transaction + ROLLBACK
START TRANSACTION;

UPDATE savings_account SET balance = 0;          -- mistake: no WHERE!
SELECT acc_no, balance FROM savings_account;     -- every balance is 0

ROLLBACK;                                        -- undo the mistake
SELECT acc_no, balance FROM savings_account;     -- balances are back

/*
7. DELETE vs TRUNCATE vs DROP

| Command  | Removes          | WHERE allowed | Rollback possible        | Table remains |
|----------|------------------|---------------|--------------------------|---------------|
| DELETE   | selected rows    | Yes           | Yes (inside transaction) | Yes           |
| TRUNCATE | all rows (fast)  | No            | No (DDL, auto commit)    | Yes           |
| DROP     | rows + structure | No            | No                       | No            |
*/

-- TRUNCATE TABLE savings_account;
-- DROP TABLE savings_account;
