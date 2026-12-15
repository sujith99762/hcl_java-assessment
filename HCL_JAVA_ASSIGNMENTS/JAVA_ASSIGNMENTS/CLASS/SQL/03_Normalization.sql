/*
Topic: Normalization (UNF -> 1NF -> 2NF -> 3NF)

Scenario:
The college keeps course registrations in one big sheet:

| reg_no | student_name | phone                     | course_code | course_name | faculty    | faculty_cabin | grade |
|--------|--------------|---------------------------|-------------|-------------|------------|---------------|-------|
| 493    | Shakeel      | 9876500001, 9876500002    | CS301       | Java        | Dr. Anil   | C-204         | A     |
| 493    | Shakeel      | 9876500001, 9876500002    | CS305       | DBMS        | Dr. Meena  | C-110         | B     |
| 501    | Rahul        | 9876500003                | CS301       | Java        | Dr. Anil   | C-204         | O     |

Problems (anomalies):
- Insert anomaly : cannot add a new course until a student registers.
- Update anomaly : if Dr. Anil changes cabin, many rows must change.
- Delete anomaly : if Rahul leaves, we may lose course details.

Task: Normalize the table step by step up to 3NF.
*/

CREATE DATABASE IF NOT EXISTS hcl_normalization;
USE hcl_normalization;

DROP TABLE IF EXISTS registration_3nf;
DROP TABLE IF EXISTS course_3nf;
DROP TABLE IF EXISTS faculty_3nf;
DROP TABLE IF EXISTS student_phone_3nf;
DROP TABLE IF EXISTS student_3nf;
DROP TABLE IF EXISTS registration_2nf;
DROP TABLE IF EXISTS course_2nf;
DROP TABLE IF EXISTS student_2nf;
DROP TABLE IF EXISTS registration_1nf;

-- -------------------------------------------------------
-- STEP 1 : 1NF
-- Rule: every cell has ONE value (atomic), no repeating groups.
-- Fix : the phone column had two numbers -> one row per phone.
-- Key : (reg_no, course_code, phone)
-- -------------------------------------------------------
CREATE TABLE registration_1nf (
    reg_no        INT,
    student_name  VARCHAR(50),
    phone         VARCHAR(15),
    course_code   VARCHAR(10),
    course_name   VARCHAR(50),
    faculty       VARCHAR(50),
    faculty_cabin VARCHAR(10),
    grade         CHAR(1),
    PRIMARY KEY (reg_no, course_code, phone)
);

INSERT INTO registration_1nf VALUES
(493, 'Shakeel', '9876500001', 'CS301', 'Java', 'Dr. Anil',  'C-204', 'A'),
(493, 'Shakeel', '9876500002', 'CS301', 'Java', 'Dr. Anil',  'C-204', 'A'),
(493, 'Shakeel', '9876500001', 'CS305', 'DBMS', 'Dr. Meena', 'C-110', 'B'),
(493, 'Shakeel', '9876500002', 'CS305', 'DBMS', 'Dr. Meena', 'C-110', 'B'),
(501, 'Rahul',   '9876500003', 'CS301', 'Java', 'Dr. Anil',  'C-204', 'O');

SELECT * FROM registration_1nf;

-- -------------------------------------------------------
-- STEP 2 : 2NF
-- Rule: 1NF + NO partial dependency
--       (non-key column must depend on the WHOLE key).
-- Partial dependencies found:
--   reg_no      -> student_name
--   course_code -> course_name, faculty, faculty_cabin
-- Fix : move them to their own tables. Phones go to a
--       separate table too because they depend only on reg_no.
-- -------------------------------------------------------
CREATE TABLE student_2nf (
    reg_no        INT PRIMARY KEY,
    student_name  VARCHAR(50)
);

CREATE TABLE course_2nf (
    course_code   VARCHAR(10) PRIMARY KEY,
    course_name   VARCHAR(50),
    faculty       VARCHAR(50),
    faculty_cabin VARCHAR(10)
);

CREATE TABLE registration_2nf (
    reg_no       INT,
    course_code  VARCHAR(10),
    grade        CHAR(1),
    PRIMARY KEY (reg_no, course_code)
);

INSERT INTO student_2nf VALUES (493, 'Shakeel'), (501, 'Rahul');
INSERT INTO course_2nf VALUES
('CS301', 'Java', 'Dr. Anil',  'C-204'),
('CS305', 'DBMS', 'Dr. Meena', 'C-110');
INSERT INTO registration_2nf VALUES
(493, 'CS301', 'A'),
(493, 'CS305', 'B'),
(501, 'CS301', 'O');

-- -------------------------------------------------------
-- STEP 3 : 3NF
-- Rule: 2NF + NO transitive dependency
--       (non-key column must not depend on another non-key column).
-- Transitive dependency found in course_2nf:
--   course_code -> faculty -> faculty_cabin
-- Fix : separate faculty table.
-- -------------------------------------------------------
CREATE TABLE student_3nf (
    reg_no        INT PRIMARY KEY,
    student_name  VARCHAR(50) NOT NULL
);

CREATE TABLE student_phone_3nf (
    reg_no  INT,
    phone   VARCHAR(15),
    PRIMARY KEY (reg_no, phone),
    FOREIGN KEY (reg_no) REFERENCES student_3nf(reg_no)
);

CREATE TABLE faculty_3nf (
    faculty_id    INT PRIMARY KEY,
    faculty_name  VARCHAR(50),
    cabin         VARCHAR(10)
);

CREATE TABLE course_3nf (
    course_code  VARCHAR(10) PRIMARY KEY,
    course_name  VARCHAR(50),
    faculty_id   INT,
    FOREIGN KEY (faculty_id) REFERENCES faculty_3nf(faculty_id)
);

CREATE TABLE registration_3nf (
    reg_no       INT,
    course_code  VARCHAR(10),
    grade        CHAR(1),
    PRIMARY KEY (reg_no, course_code),
    FOREIGN KEY (reg_no) REFERENCES student_3nf(reg_no),
    FOREIGN KEY (course_code) REFERENCES course_3nf(course_code)
);

INSERT INTO student_3nf VALUES (493, 'Shakeel'), (501, 'Rahul');
INSERT INTO student_phone_3nf VALUES
(493, '9876500001'),
(493, '9876500002'),
(501, '9876500003');
INSERT INTO faculty_3nf VALUES (1, 'Dr. Anil', 'C-204'), (2, 'Dr. Meena', 'C-110');
INSERT INTO course_3nf VALUES ('CS301', 'Java', 1), ('CS305', 'DBMS', 2);
INSERT INTO registration_3nf VALUES
(493, 'CS301', 'A'),
(493, 'CS305', 'B'),
(501, 'CS301', 'O');

-- Update anomaly is solved: cabin changes in ONE row only
UPDATE faculty_3nf SET cabin = 'C-301' WHERE faculty_name = 'Dr. Anil';

-- Rebuild the original sheet using JOINs
SELECT s.reg_no, s.student_name, c.course_code, c.course_name,
       f.faculty_name, f.cabin, r.grade
FROM registration_3nf r
JOIN student_3nf s ON r.reg_no = s.reg_no
JOIN course_3nf  c ON r.course_code = c.course_code
JOIN faculty_3nf f ON c.faculty_id = f.faculty_id
ORDER BY s.reg_no, c.course_code;
