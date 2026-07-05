-- ============================================================
-- Student Management System - MySQL Schema
-- ============================================================

CREATE DATABASE IF NOT EXISTS sms_db;
USE sms_db;

CREATE TABLE IF NOT EXISTS students (
    id               INT AUTO_INCREMENT PRIMARY KEY,
    name             VARCHAR(100) NOT NULL,
    email            VARCHAR(100) UNIQUE,
    phone            VARCHAR(20),
    major            VARCHAR(100),
    enrollment_year  INT,
    gpa              DECIMAL(3,2) DEFAULT 0.00
);

CREATE TABLE IF NOT EXISTS courses (
    id                INT AUTO_INCREMENT PRIMARY KEY,
    course_code       VARCHAR(20) UNIQUE NOT NULL,
    course_name       VARCHAR(150) NOT NULL,
    credits           INT NOT NULL,
    instructor_name   VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS enrollments (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    student_id     INT NOT NULL,
    course_id      INT NOT NULL,
    semester       VARCHAR(20) NOT NULL,
    letter_grade   VARCHAR(2),
    FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE,
    FOREIGN KEY (course_id)  REFERENCES courses(id)  ON DELETE CASCADE,
    UNIQUE KEY unique_enrollment (student_id, course_id, semester)
);

-- ---------------- Sample seed data (optional) ----------------

INSERT INTO students (name, email, phone, major, enrollment_year, gpa) VALUES
('Aisha Khan',   'aisha.khan@example.com',   '555-0101', 'Computer Science', 2024, 0.00),
('Ravi Verma',   'ravi.verma@example.com',   '555-0102', 'Mathematics',      2023, 0.00),
('Emily Chen',   'emily.chen@example.com',   '555-0103', 'Physics',          2024, 0.00);

INSERT INTO courses (course_code, course_name, credits, instructor_name) VALUES
('CS101', 'Introduction to Programming', 4, 'Dr. Sharma'),
('MA201', 'Linear Algebra',              3, 'Dr. Gupta'),
('PH150', 'Classical Mechanics',         4, 'Dr. Rao');

INSERT INTO enrollments (student_id, course_id, semester, letter_grade) VALUES
(1, 1, 'Fall2025', 'A'),
(1, 2, 'Fall2025', 'B+'),
(2, 2, 'Fall2025', 'A-'),
(3, 3, 'Fall2025', NULL);
