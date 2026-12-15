/*
Question: SQL Practice Problem - Bus Ticket Booking System

Scenario:
An online bus booking website (like a mini RedBus) needs a
database for operators, buses, routes, trips, passengers,
bookings and payments.

Part A: Create all tables with proper keys and constraints.
Part B: Insert sample data.
Part C: Answer the business questions below.

Questions:
1.  List all trips from Guntur with bus name and departure time.
2.  Show all bookings of the passenger 'Shakeel'.
3.  Total revenue earned by each operator.
4.  Number of bookings for each route (highest first).
5.  Find trips that still have seats available.
6.  Passengers who have never booked a ticket.
7.  Most booked route.
8.  Average ticket fare for AC and Non-AC buses.
9.  Bookings whose payment failed or is pending.
10. Cancel a booking and mark its payment as REFUNDED.
11. Daily booking count for December 2026.
12. Top 2 passengers by amount spent.
*/

CREATE DATABASE IF NOT EXISTS bus_booking;
USE bus_booking;

DROP TABLE IF EXISTS payment;
DROP TABLE IF EXISTS booking;
DROP TABLE IF EXISTS passenger;
DROP TABLE IF EXISTS trip;
DROP TABLE IF EXISTS route;
DROP TABLE IF EXISTS bus;
DROP TABLE IF EXISTS operator;

-- ================= PART A : TABLES =================

CREATE TABLE operator (
    operator_id    INT PRIMARY KEY,
    operator_name  VARCHAR(50) NOT NULL,
    contact        VARCHAR(15)
);

CREATE TABLE bus (
    bus_id        INT PRIMARY KEY,
    bus_number    VARCHAR(15) UNIQUE NOT NULL,
    bus_type      VARCHAR(10) CHECK (bus_type IN ('AC', 'NON-AC')),
    total_seats   INT CHECK (total_seats > 0),
    operator_id   INT,
    FOREIGN KEY (operator_id) REFERENCES operator(operator_id)
);

CREATE TABLE route (
    route_id     INT PRIMARY KEY,
    from_city    VARCHAR(30) NOT NULL,
    to_city      VARCHAR(30) NOT NULL,
    distance_km  INT
);

CREATE TABLE trip (
    trip_id         INT PRIMARY KEY,
    bus_id          INT,
    route_id        INT,
    journey_date    DATE,
    departure_time  TIME,
    fare            DECIMAL(8,2),
    FOREIGN KEY (bus_id) REFERENCES bus(bus_id),
    FOREIGN KEY (route_id) REFERENCES route(route_id)
);

CREATE TABLE passenger (
    passenger_id  INT PRIMARY KEY,
    name          VARCHAR(40) NOT NULL,
    phone         VARCHAR(15) UNIQUE,
    gender        CHAR(1) CHECK (gender IN ('M', 'F'))
);

CREATE TABLE booking (
    booking_id    INT PRIMARY KEY,
    trip_id       INT,
    passenger_id  INT,
    seat_no       INT,
    booked_on     DATE,
    status        VARCHAR(10) DEFAULT 'CONFIRMED',
    UNIQUE (trip_id, seat_no),                     -- one seat cannot be sold twice
    FOREIGN KEY (trip_id) REFERENCES trip(trip_id),
    FOREIGN KEY (passenger_id) REFERENCES passenger(passenger_id)
);

CREATE TABLE payment (
    payment_id   INT PRIMARY KEY,
    booking_id   INT UNIQUE,
    amount       DECIMAL(8,2),
    method       VARCHAR(10),
    pay_status   VARCHAR(10),
    FOREIGN KEY (booking_id) REFERENCES booking(booking_id)
);

-- ================= PART B : DATA =================

INSERT INTO operator VALUES
(1, 'APSRTC',            '0866-2570005'),
(2, 'Orange Travels',    '9000012345'),
(3, 'Kaveri Travels',    '9000067890');

INSERT INTO bus VALUES
(11, 'AP16Z1234', 'AC',     4, 1),
(12, 'AP07T5678', 'NON-AC', 5, 1),
(13, 'TS09K4321', 'AC',     4, 2),
(14, 'AP39M8765', 'AC',     4, 3);

INSERT INTO route VALUES
(101, 'Guntur',     'Hyderabad', 270),
(102, 'Vijayawada', 'Bangalore', 640),
(103, 'Guntur',     'Chennai',   410),
(104, 'Hyderabad',  'Vizag',     620);

INSERT INTO trip VALUES
(1001, 11, 101, '2026-12-20', '21:30:00', 850.00),
(1002, 12, 101, '2026-12-20', '07:00:00', 450.00),
(1003, 13, 102, '2026-12-21', '19:45:00', 1450.00),
(1004, 14, 103, '2026-12-22', '22:00:00', 950.00),
(1005, 13, 104, '2026-12-24', '20:15:00', 1300.00);

INSERT INTO passenger VALUES
(1, 'Shakeel', '9876500001', 'M'),
(2, 'Priya',   '9876500002', 'F'),
(3, 'Rahul',   '9876500003', 'M'),
(4, 'Divya',   '9876500004', 'F'),
(5, 'Manoj',   '9876500005', 'M');      -- has not booked yet

INSERT INTO booking (booking_id, trip_id, passenger_id, seat_no, booked_on, status) VALUES
(5001, 1001, 1, 1, '2026-12-10', 'CONFIRMED'),
(5002, 1001, 2, 2, '2026-12-10', 'CONFIRMED'),
(5003, 1001, 3, 3, '2026-12-11', 'CONFIRMED'),
(5004, 1001, 4, 4, '2026-12-12', 'CONFIRMED'),   -- trip 1001 is now full
(5005, 1003, 1, 1, '2026-12-12', 'CONFIRMED'),
(5006, 1004, 3, 2, '2026-12-13', 'CONFIRMED'),
(5007, 1002, 2, 5, '2026-12-13', 'CONFIRMED'),
(5008, 1005, 4, 1, '2026-12-14', 'CONFIRMED');

INSERT INTO payment VALUES
(9001, 5001, 850.00,  'UPI',  'SUCCESS'),
(9002, 5002, 850.00,  'CARD', 'SUCCESS'),
(9003, 5003, 850.00,  'UPI',  'SUCCESS'),
(9004, 5004, 850.00,  'UPI',  'PENDING'),
(9005, 5005, 1450.00, 'CARD', 'SUCCESS'),
(9006, 5006, 950.00,  'UPI',  'FAILED'),
(9007, 5007, 450.00,  'CASH', 'SUCCESS'),
(9008, 5008, 1300.00, 'UPI',  'SUCCESS');

-- ================= PART C : QUESTIONS =================

-- 1.
SELECT t.trip_id, b.bus_number, r.to_city, t.journey_date, t.departure_time
FROM trip t
JOIN bus b   ON t.bus_id = b.bus_id
JOIN route r ON t.route_id = r.route_id
WHERE r.from_city = 'Guntur';

-- 2.
SELECT bk.booking_id, r.from_city, r.to_city, t.journey_date, bk.seat_no
FROM booking bk
JOIN passenger p ON bk.passenger_id = p.passenger_id
JOIN trip t      ON bk.trip_id = t.trip_id
JOIN route r     ON t.route_id = r.route_id
WHERE p.name = 'Shakeel';

-- 3. Only successful payments count as revenue
SELECT o.operator_name, SUM(pay.amount) AS revenue
FROM payment pay
JOIN booking bk ON pay.booking_id = bk.booking_id
JOIN trip t     ON bk.trip_id = t.trip_id
JOIN bus b      ON t.bus_id = b.bus_id
JOIN operator o ON b.operator_id = o.operator_id
WHERE pay.pay_status = 'SUCCESS'
GROUP BY o.operator_name
ORDER BY revenue DESC;

-- 4.
SELECT CONCAT(r.from_city, ' -> ', r.to_city) AS route, COUNT(bk.booking_id) AS bookings
FROM route r
LEFT JOIN trip t     ON r.route_id = t.route_id
LEFT JOIN booking bk ON t.trip_id = bk.trip_id
GROUP BY r.route_id, r.from_city, r.to_city
ORDER BY bookings DESC;

-- 5.
SELECT t.trip_id, b.total_seats,
       COUNT(bk.booking_id) AS booked,
       b.total_seats - COUNT(bk.booking_id) AS seats_left
FROM trip t
JOIN bus b ON t.bus_id = b.bus_id
LEFT JOIN booking bk ON t.trip_id = bk.trip_id AND bk.status = 'CONFIRMED'
GROUP BY t.trip_id, b.total_seats
HAVING seats_left > 0;

-- 6.
SELECT p.name
FROM passenger p
LEFT JOIN booking bk ON p.passenger_id = bk.passenger_id
WHERE bk.booking_id IS NULL;

-- 7.
SELECT r.from_city, r.to_city, COUNT(*) AS total_bookings
FROM booking bk
JOIN trip t  ON bk.trip_id = t.trip_id
JOIN route r ON t.route_id = r.route_id
GROUP BY r.route_id, r.from_city, r.to_city
ORDER BY total_bookings DESC
LIMIT 1;

-- 8.
SELECT b.bus_type, ROUND(AVG(t.fare), 2) AS avg_fare
FROM trip t
JOIN bus b ON t.bus_id = b.bus_id
GROUP BY b.bus_type;

-- 9.
SELECT bk.booking_id, p.name, pay.amount, pay.pay_status
FROM payment pay
JOIN booking bk  ON pay.booking_id = bk.booking_id
JOIN passenger p ON bk.passenger_id = p.passenger_id
WHERE pay.pay_status IN ('FAILED', 'PENDING');

-- 10.
UPDATE booking SET status = 'CANCELLED' WHERE booking_id = 5003;
UPDATE payment SET pay_status = 'REFUNDED' WHERE booking_id = 5003;
SELECT bk.booking_id, bk.status, pay.pay_status
FROM booking bk JOIN payment pay ON bk.booking_id = pay.booking_id
WHERE bk.booking_id = 5003;

-- 11.
SELECT booked_on, COUNT(*) AS bookings
FROM booking
WHERE booked_on BETWEEN '2026-12-01' AND '2026-12-31'
GROUP BY booked_on
ORDER BY booked_on;

-- 12.
SELECT p.name, SUM(pay.amount) AS total_spent
FROM payment pay
JOIN booking bk  ON pay.booking_id = bk.booking_id
JOIN passenger p ON bk.passenger_id = p.passenger_id
WHERE pay.pay_status = 'SUCCESS'
GROUP BY p.name
ORDER BY total_spent DESC
LIMIT 2;

-- Seat rule test: selling seat 1 of trip 1001 again fails (UNIQUE)
-- INSERT INTO booking VALUES (5009, 1001, 5, 1, '2026-12-15', 'CONFIRMED');
