/*
Question: CRUD - IN, NOT IN, BETWEEN and LIKE

Scenario:
The placement cell keeps the details of students who
applied for campus drives.

Questions:
1.  Students from CSE, IT or AI-ML branches (IN).
2.  Students NOT from CSE and ECE (NOT IN).
3.  Students with CGPA between 7.5 and 9 (BETWEEN).
4.  Students whose CGPA is NOT between 6 and 8.
5.  Students who applied between 1-Nov-2026 and 30-Nov-2026.
6.  Names starting with 'S'.
7.  Names ending with 'a'.
8.  Names that contain 'ee'.
9.  Email ids from gmail.com.
10. Names with exactly 5 letters ( _ wildcard ).
11. Names whose second letter is 'a'.
12. Roll numbers that do NOT start with 'AP23'.
13. Combine IN + BETWEEN + LIKE in one query.
14. Use IN with a sub-query (students placed in companies
    offering more than 10 LPA).
*/

CREATE DATABASE IF NOT EXISTS hcl_placements;
USE hcl_placements;

DROP TABLE IF EXISTS placement_offer;
DROP TABLE IF EXISTS applicant;

CREATE TABLE applicant (
    roll_no      VARCHAR(12) PRIMARY KEY,
    name         VARCHAR(40),
    branch       VARCHAR(10),
    cgpa         DECIMAL(4,2),
    email        VARCHAR(60),
    applied_on   DATE
);

INSERT INTO applicant VALUES
('AP23CSE101', 'Sravani',  'CSE',   8.90, 'sravani@gmail.com',   '2026-11-05'),
('AP23ECE102', 'Rakesh',   'ECE',   7.10, 'rakesh@yahoo.com',    '2026-10-28'),
('AP23IT103',  'Sameer',   'IT',    9.30, 'sameer@gmail.com',    '2026-11-12'),
('AP22MEC104', 'Pavani',   'MECH',  6.40, 'pavani@outlook.com',  '2026-11-20'),
('AP23AIM105', 'Deepa',    'AI-ML', 7.80, 'deepa@gmail.com',     '2026-12-02'),
('AP23CSE106', 'Naveena',  'CSE',   5.90, 'naveena@srmap.edu.in','2026-11-18'),
('AP24EEE107', 'Sai Teja', 'EEE',   8.20, 'saiteja@gmail.com',   '2026-11-25'),
('AP23CSE108', 'Manasa',   'CSE',   7.60, 'manasa@yahoo.com',    '2026-11-30');

CREATE TABLE placement_offer (
    roll_no   VARCHAR(12),
    company   VARCHAR(30),
    lpa       DECIMAL(5,2),
    FOREIGN KEY (roll_no) REFERENCES applicant(roll_no)
);

INSERT INTO placement_offer VALUES
('AP23IT103',  'Amazon',   18.00),
('AP23CSE101', 'HCLTech',   6.50),
('AP24EEE107', 'Siemens',  11.00),
('AP23CSE108', 'TCS',       4.00);

-- 1. IN
SELECT name, branch FROM applicant
WHERE branch IN ('CSE', 'IT', 'AI-ML');

-- 2. NOT IN
SELECT name, branch FROM applicant
WHERE branch NOT IN ('CSE', 'ECE');

-- 3. BETWEEN (both ends included)
SELECT name, cgpa FROM applicant
WHERE cgpa BETWEEN 7.5 AND 9;

-- 4. NOT BETWEEN
SELECT name, cgpa FROM applicant
WHERE cgpa NOT BETWEEN 6 AND 8;

-- 5. BETWEEN with dates
SELECT name, applied_on FROM applicant
WHERE applied_on BETWEEN '2026-11-01' AND '2026-11-30';

-- 6. LIKE 'S%'  -> starts with S
SELECT name FROM applicant WHERE name LIKE 'S%';

-- 7. LIKE '%a'  -> ends with a
SELECT name FROM applicant WHERE name LIKE '%a';

-- 8. LIKE '%ee%' -> contains ee
SELECT name FROM applicant WHERE name LIKE '%ee%';

-- 9.
SELECT name, email FROM applicant WHERE email LIKE '%@gmail.com';

-- 10. exactly 5 characters
SELECT name FROM applicant WHERE name LIKE '_____';

-- 11. second letter is a
SELECT name FROM applicant WHERE name LIKE '_a%';

-- 12. NOT LIKE
SELECT roll_no, name FROM applicant WHERE roll_no NOT LIKE 'AP23%';

-- 13. Combined
SELECT name, branch, cgpa, email FROM applicant
WHERE branch IN ('CSE', 'IT', 'EEE')
  AND cgpa BETWEEN 8 AND 10
  AND email LIKE '%gmail%';

-- 14. IN with sub-query
SELECT name, branch FROM applicant
WHERE roll_no IN (SELECT roll_no FROM placement_offer WHERE lpa > 10);
