/*
Topic: Relationships between Tables

Scenario:
A software company stores employees, the laptop given to
each employee, the teams they work in and the projects
they are assigned to.

Requirements:
1. One-to-One   (1:1) -> Employee  - Laptop
                          (one employee gets exactly one laptop)
2. One-to-Many  (1:N) -> Team      - Employee
                          (one team has many employees)
3. Many-to-Many (M:N) -> Employee  - Project
                          (needs a junction / bridge table)
4. Write JOIN queries to read data from each relationship.
*/

CREATE DATABASE IF NOT EXISTS hcl_company;
USE hcl_company;

DROP TABLE IF EXISTS employee_project;
DROP TABLE IF EXISTS project;
DROP TABLE IF EXISTS laptop;
DROP TABLE IF EXISTS employee;
DROP TABLE IF EXISTS team;

-- 2. 1:N  -> parent side
CREATE TABLE team (
    team_id    INT PRIMARY KEY,
    team_name  VARCHAR(40) NOT NULL
);

-- 2. 1:N  -> child side (many employees point to one team)
CREATE TABLE employee (
    emp_id     INT PRIMARY KEY,
    emp_name   VARCHAR(50) NOT NULL,
    team_id    INT,
    FOREIGN KEY (team_id) REFERENCES team(team_id)
);

-- 1. 1:1  -> UNIQUE on the foreign key makes it one-to-one
CREATE TABLE laptop (
    laptop_id   INT PRIMARY KEY,
    model       VARCHAR(40),
    emp_id      INT UNIQUE,
    FOREIGN KEY (emp_id) REFERENCES employee(emp_id)
);

-- 3. M:N
CREATE TABLE project (
    project_id    INT PRIMARY KEY,
    project_name  VARCHAR(50)
);

CREATE TABLE employee_project (
    emp_id      INT,
    project_id  INT,
    role        VARCHAR(30),
    PRIMARY KEY (emp_id, project_id),
    FOREIGN KEY (emp_id) REFERENCES employee(emp_id),
    FOREIGN KEY (project_id) REFERENCES project(project_id)
);

INSERT INTO team VALUES
(10, 'Backend'),
(20, 'Frontend'),
(30, 'Testing');

INSERT INTO employee VALUES
(1, 'Rahul', 10),
(2, 'Priya', 10),
(3, 'Arjun', 20),
(4, 'Divya', 30),
(5, 'Kiran', NULL);          -- not yet in a team

INSERT INTO laptop VALUES
(501, 'Dell Latitude 5440', 1),
(502, 'HP EliteBook 840',   2),
(503, 'Lenovo ThinkPad E14', 3);

INSERT INTO project VALUES
(100, 'Banking App'),
(200, 'Hospital Portal'),
(300, 'E-Commerce Site');

INSERT INTO employee_project VALUES
(1, 100, 'Developer'),
(1, 300, 'Reviewer'),
(2, 100, 'Developer'),
(3, 300, 'UI Developer'),
(4, 100, 'Tester'),
(4, 200, 'Tester');

-- 4a. 1:1 -> which laptop does each employee have?
SELECT e.emp_name, l.model
FROM employee e
LEFT JOIN laptop l ON e.emp_id = l.emp_id;

-- 4b. 1:N -> employees in every team, and count per team
SELECT t.team_name, e.emp_name
FROM team t
JOIN employee e ON t.team_id = e.team_id
ORDER BY t.team_name;

SELECT t.team_name, COUNT(e.emp_id) AS members
FROM team t
LEFT JOIN employee e ON t.team_id = e.team_id
GROUP BY t.team_name;

-- 4c. M:N -> who works on which project
SELECT e.emp_name, p.project_name, ep.role
FROM employee_project ep
JOIN employee e ON ep.emp_id = e.emp_id
JOIN project  p ON ep.project_id = p.project_id
ORDER BY p.project_name;

-- Employees working on more than one project
SELECT e.emp_name, COUNT(*) AS project_count
FROM employee_project ep
JOIN employee e ON ep.emp_id = e.emp_id
GROUP BY e.emp_name
HAVING COUNT(*) > 1;

-- 1:1 rule test: giving a second laptop to Rahul fails (UNIQUE)
-- INSERT INTO laptop VALUES (504, 'MacBook Air', 1);
