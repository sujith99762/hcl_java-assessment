/*
Question: CRUD - SELECT with WHERE, AND, OR, NOT, ORDER BY

Scenario:
An IT company has an employee table. Answer the HR team's
questions using SELECT queries.

Questions:
1.  Show all employees.
2.  Show only name, designation and salary.
3.  Employees working in Hyderabad.
4.  Employees with salary more than 60000.
5.  Developers in Bangalore (AND).
6.  Employees in Chennai OR Pune.
7.  Employees who are NOT in the Testing department.
8.  Developers earning above 50000 in Hyderabad or Bangalore
    (AND + OR with brackets).
9.  Employees whose manager is not assigned (IS NULL).
10. Sort by salary highest first.
11. Sort by department, then by name.
12. Top 3 highest paid employees (LIMIT).
13. Use column alias and a calculated column (annual salary).
14. Unique list of cities (DISTINCT).
*/

CREATE DATABASE IF NOT EXISTS hcl_hr;
USE hcl_hr;

DROP TABLE IF EXISTS emp;

CREATE TABLE emp (
    emp_id       INT PRIMARY KEY,
    emp_name     VARCHAR(40),
    department   VARCHAR(20),
    designation  VARCHAR(30),
    city         VARCHAR(20),
    salary       INT,
    experience   INT,
    manager_id   INT
);

INSERT INTO emp VALUES
(201, 'Ravi Teja',     'Development', 'Developer',        'Hyderabad', 65000, 4, 210),
(202, 'Anusha',        'Testing',     'QA Engineer',      'Chennai',   42000, 2, 211),
(203, 'Mahesh',        'Development', 'Developer',        'Bangalore', 72000, 5, 210),
(204, 'Swathi',        'HR',          'HR Executive',     'Hyderabad', 38000, 1, NULL),
(205, 'Naveen',        'Development', 'Junior Developer', 'Pune',      35000, 0, 210),
(206, 'Harika',        'Support',     'Support Engineer', 'Chennai',   30000, 1, 212),
(207, 'Sai Krishna',   'Development', 'Developer',        'Bangalore', 48000, 2, 210),
(208, 'Bhavana',       'Testing',     'Automation Tester','Pune',      55000, 3, 211),
(209, 'Ganesh',        'Development', 'Developer',        'Hyderabad', 51000, 3, 210),
(210, 'Srinivas',      'Development', 'Tech Lead',        'Hyderabad', 120000, 10, NULL);

-- 1.
SELECT * FROM emp;

-- 2.
SELECT emp_name, designation, salary FROM emp;

-- 3.
SELECT * FROM emp WHERE city = 'Hyderabad';

-- 4.
SELECT emp_name, salary FROM emp WHERE salary > 60000;

-- 5. AND
SELECT emp_name, city FROM emp
WHERE designation = 'Developer' AND city = 'Bangalore';

-- 6. OR
SELECT emp_name, city FROM emp
WHERE city = 'Chennai' OR city = 'Pune';

-- 7. NOT
SELECT emp_name, department FROM emp
WHERE NOT department = 'Testing';

-- 8. AND + OR (brackets are important)
SELECT emp_name, city, salary FROM emp
WHERE designation = 'Developer'
  AND salary > 50000
  AND (city = 'Hyderabad' OR city = 'Bangalore');

-- 9. NULL check
SELECT emp_name FROM emp WHERE manager_id IS NULL;

-- 10. ORDER BY DESC
SELECT emp_name, salary FROM emp ORDER BY salary DESC;

-- 11. ORDER BY two columns
SELECT department, emp_name FROM emp ORDER BY department ASC, emp_name ASC;

-- 12. LIMIT
SELECT emp_name, salary FROM emp ORDER BY salary DESC LIMIT 3;

-- 13. Alias + calculated column
SELECT emp_name AS name,
       salary AS monthly_salary,
       salary * 12 AS annual_salary
FROM emp
WHERE experience >= 3;

-- 14. DISTINCT
SELECT DISTINCT city FROM emp ORDER BY city;
