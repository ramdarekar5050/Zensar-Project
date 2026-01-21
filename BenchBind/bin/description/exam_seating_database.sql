/* =========================================================
   DATABASE NAME : exam_seating
   PROJECT       : Digital Exam Hall Seat Allocation System
   DESCRIPTION   : Stores admin login and student seat data
   ========================================================= */

-- 1. CREATE DATABASE
CREATE DATABASE IF NOT EXISTS exam_seating;
USE exam_seating;

-- =========================================================
-- 2. ADMIN TABLE (FOR LOGIN)
-- =========================================================
CREATE TABLE IF NOT EXISTS admin (
    admin_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(50) NOT NULL
);

-- DEFAULT ADMIN ACCOUNT
INSERT INTO admin (username, password)
VALUES ('admin', 'admin123')
ON DUPLICATE KEY UPDATE username = username;

-- =========================================================
-- 3. STUDENTS TABLE (SEAT ALLOCATION)
-- =========================================================
CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    roll_no VARCHAR(20) UNIQUE NOT NULL,
    name VARCHAR(50) NOT NULL,
    subject_code VARCHAR(20) NOT NULL,
    hall_no INT NOT NULL,
    seat_no INT NOT NULL
);

-- =========================================================
-- 4. CONSTRAINTS
-- =========================================================

-- Prevent same seat in same hall
ALTER TABLE students
ADD CONSTRAINT unique_hall_seat UNIQUE (hall_no, seat_no);



