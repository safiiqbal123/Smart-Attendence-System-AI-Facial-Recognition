CREATE DATABASE IF NOT EXISTS student_db;
USE student_db;

CREATE TABLE IF NOT EXISTS admins (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE,
    password VARCHAR(50)
);

INSERT IGNORE INTO admins(username, password)
VALUES ('admin', 'admin123');

CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    roll_no VARCHAR(50) UNIQUE,
    email VARCHAR(100),
    department VARCHAR(100),
    class_name VARCHAR(100),
    face_folder VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS attendance (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT,
    date DATE,
    time TIME,
    status VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS email_alerts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT,
    alert_date DATE
);
