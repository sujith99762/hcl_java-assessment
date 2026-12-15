/*
Question: CRUD - CREATE and INSERT

Scenario:
A mobile shop wants to store the details of the phones
it sells.

Requirements:
1. Create the database and select it.
2. Create the table "smartphone" with suitable data types.
3. Insert one row with all columns.
4. Insert one row with only selected columns.
5. Insert many rows in a single INSERT.
6. Create a copy of the table structure and copy
   selected rows into it (INSERT INTO ... SELECT).
7. Check the structure using DESCRIBE.
*/

-- 1.
CREATE DATABASE IF NOT EXISTS mobile_shop;
USE mobile_shop;

DROP TABLE IF EXISTS premium_phones;
DROP TABLE IF EXISTS smartphone;

-- 2.
CREATE TABLE smartphone (
    phone_id     INT AUTO_INCREMENT PRIMARY KEY,
    brand        VARCHAR(30) NOT NULL,
    model        VARCHAR(50) NOT NULL,
    ram_gb       TINYINT,
    storage_gb   SMALLINT,
    price        DECIMAL(10,2),
    launch_date  DATE,
    is_5g        BOOLEAN DEFAULT TRUE,
    stock        INT DEFAULT 0
);

-- 3. All columns (in table order)
INSERT INTO smartphone
VALUES (1, 'Samsung', 'Galaxy S24', 8, 256, 74999.00, '2024-01-17', TRUE, 12);

-- 4. Selected columns (others take DEFAULT / NULL)
INSERT INTO smartphone (brand, model, price)
VALUES ('Nokia', '105 Classic', 1299.00);

-- 5. Many rows at once
INSERT INTO smartphone (brand, model, ram_gb, storage_gb, price, launch_date, is_5g, stock) VALUES
('Apple',   'iPhone 15',        6, 128, 69900.00, '2023-09-22', TRUE,  8),
('OnePlus', 'Nord CE 4',        8, 128, 24999.00, '2024-04-01', TRUE, 20),
('Redmi',   'Note 13',          6, 128, 16999.00, '2024-01-04', TRUE, 35),
('Realme',  'Narzo 70',         6, 128, 13999.00, '2024-03-19', TRUE, 18),
('Samsung', 'Galaxy A15',       4, 128, 12999.00, '2024-01-10', FALSE, 25),
('Google',  'Pixel 8a',         8, 128, 52999.00, '2024-05-14', TRUE,  5),
('Vivo',    'T3 Ultra',         8, 256, 31999.00, '2024-09-12', TRUE, 10);

SELECT * FROM smartphone;

-- 6. Copy structure + copy selected rows
CREATE TABLE premium_phones LIKE smartphone;

INSERT INTO premium_phones
SELECT * FROM smartphone WHERE price >= 50000;

SELECT brand, model, price FROM premium_phones;

-- 7.
DESCRIBE smartphone;
SELECT COUNT(*) AS total_phones FROM smartphone;
