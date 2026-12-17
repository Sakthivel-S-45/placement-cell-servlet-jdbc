-- Placement Cell - Candidate Portal
-- Run this once in MySQL Workbench or the mysql command line

CREATE DATABASE IF NOT EXISTS kce_wad;
USE kce_wad;

CREATE TABLE IF NOT EXISTS candidate_users (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    username   VARCHAR(50)  NOT NULL UNIQUE,
    password   VARCHAR(50)  NOT NULL,
    email      VARCHAR(100),
    created_at TIMESTAMP    DEFAULT CURRENT_TIMESTAMP
);