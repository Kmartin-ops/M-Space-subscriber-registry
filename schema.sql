
-- 1. Create the database
CREATE DATABASE IF NOT EXISTS mspace_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

-- 2.Switch to the created db
USE mspace_db;

-- 3. Create the subscribers table
CREATE TABLE IF NOT EXISTS subscribers (
                                           id INT AUTO_INCREMENT PRIMARY KEY,
                                           full_name VARCHAR(150) NOT NULL,
    phone  VARCHAR(20)  NOT NULL UNIQUE,
    status  ENUM('Active','Inactive') NOT NULL
    );

-- 4. Seed test rows
INSERT INTO subscribers (full_name, phone, status) VALUES
        ('Alice Wanjiru', '254712345678', 'Active'),
        ('Brian Otieno',  '254798765432', 'Inactive');