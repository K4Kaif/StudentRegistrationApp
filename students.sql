-- Run this first in MySQL to create the database and table.
-- Simple explanation: is file se ek database aur ek table banega
-- jaha student ka data store hoga.

CREATE DATABASE IF NOT EXISTS student_db;

USE student_db;

CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,   -- automatic unique number for each student
    name VARCHAR(100) NOT NULL,          -- student ka naam
    email VARCHAR(100) NOT NULL          -- student ka email
);
