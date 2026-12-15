/*
Topic: RDBMS - Keys and Constraints

Scenario:
Design the tables for a college department and its students
so that wrong data can never be entered.

Requirements:
1. PRIMARY KEY      - uniquely identify each row
2. FOREIGN KEY      - student must belong to an existing department
3. UNIQUE           - email and roll number cannot repeat
4. NOT NULL         - name is compulsory
5. CHECK            - CGPA between 0 and 10, age >= 17
6. DEFAULT          - joining year and status have default values
7. AUTO_INCREMENT   - id generated automatically
8. Show the error cases (commented, run one by one to see the error)

Theory:
Super key     -> any set of columns that identifies a row
Candidate key -> smallest super key (roll_no, email, student_id)
Primary key   -> the candidate key we choose (student_id)
Alternate key -> remaining candidate keys (roll_no, email)
Foreign key   -> column that refers to the primary key of another table
Composite key -> primary key made of two or more columns
*/

CREATE DATABASE IF NOT EXISTS hcl_college;
USE hcl_college;

DROP TABLE IF EXISTS lab_attendance;
DROP TABLE IF EXISTS student;
DROP TABLE IF EXISTS department;

-- 1. Parent table
CREATE TABLE department (
    dept_id     INT PRIMARY KEY,
    dept_name   VARCHAR(50) NOT NULL UNIQUE,
    hod_name    VARCHAR(50)
);

-- 2 to 7. Child table with all constraints
CREATE TABLE student (
    student_id   INT AUTO_INCREMENT PRIMARY KEY,
    roll_no      VARCHAR(15) NOT NULL UNIQUE,
    full_name    VARCHAR(60) NOT NULL,
    email        VARCHAR(80) UNIQUE,
    age          INT CHECK (age >= 17),
    cgpa         DECIMAL(4,2) CHECK (cgpa BETWEEN 0 AND 10),
    join_year    INT DEFAULT 2023,
    status       VARCHAR(10) DEFAULT 'ACTIVE',
    dept_id      INT NOT NULL,
    CONSTRAINT fk_student_dept
        FOREIGN KEY (dept_id) REFERENCES department(dept_id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

-- Composite primary key example
CREATE TABLE lab_attendance (
    student_id  INT,
    lab_date    DATE,
    present     BOOLEAN DEFAULT TRUE,
    PRIMARY KEY (student_id, lab_date),
    FOREIGN KEY (student_id) REFERENCES student(student_id) ON DELETE CASCADE
);

INSERT INTO department VALUES
(1, 'CSE', 'Dr. Ramesh'),
(2, 'ECE', 'Dr. Lakshmi'),
(3, 'EEE', 'Dr. Suresh');

INSERT INTO student (roll_no, full_name, email, age, cgpa, dept_id) VALUES
('AP23CSE001', 'Rahul Varma',  'rahul@srmap.edu.in', 20, 8.40, 1),
('AP23CSE002', 'Priya Reddy',  'priya@srmap.edu.in', 21, 9.10, 1),
('AP23ECE001', 'Kiran Kumar',  'kiran@srmap.edu.in', 20, 7.25, 2);

-- DEFAULT values are filled automatically
INSERT INTO student (roll_no, full_name, age, cgpa, dept_id, join_year)
VALUES ('AP24EEE001', 'Sneha Rao', 19, 8.00, 3, 2024);

INSERT INTO lab_attendance VALUES
(1, '2026-11-16', TRUE),
(1, '2026-11-17', FALSE),
(2, '2026-11-16', TRUE);

SELECT * FROM department;
SELECT * FROM student;
SELECT * FROM lab_attendance;

-- 8. Error cases (remove the -- one line at a time to test)

-- Duplicate primary key
-- INSERT INTO department VALUES (1, 'MECH', 'Dr. Ravi');

-- NOT NULL violated
-- INSERT INTO student (roll_no, age, cgpa, dept_id) VALUES ('AP23CSE009', 20, 8.0, 1);

-- UNIQUE violated (same email)
-- INSERT INTO student (roll_no, full_name, email, age, cgpa, dept_id) VALUES ('AP23CSE010', 'Test', 'rahul@srmap.edu.in', 20, 8.0, 1);

-- CHECK violated (CGPA 11)
-- INSERT INTO student (roll_no, full_name, age, cgpa, dept_id) VALUES ('AP23CSE011', 'Test', 20, 11.0, 1);

-- FOREIGN KEY violated (department 9 does not exist)
-- INSERT INTO student (roll_no, full_name, age, cgpa, dept_id) VALUES ('AP23CSE012', 'Test', 20, 8.0, 9);

-- ON DELETE RESTRICT (CSE has students, so it cannot be deleted)
-- DELETE FROM department WHERE dept_id = 1;

-- ON UPDATE CASCADE (student rows follow the new id)
UPDATE department SET dept_id = 30 WHERE dept_id = 3;
SELECT full_name, dept_id FROM student WHERE full_name = 'Sneha Rao';

-- Adding / removing constraints later
ALTER TABLE department ADD CONSTRAINT chk_dept_name CHECK (CHAR_LENGTH(dept_name) >= 2);
ALTER TABLE student MODIFY full_name VARCHAR(80) NOT NULL;
