-- ==============================
-- 📘 STUDENT DATABASE
-- ==============================
CREATE DATABASE IF NOT EXISTS student;
USE student;

-- 🧍‍♂️ Student Details Table
CREATE TABLE details (
    reg_no BIGINT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    gender VARCHAR(6),
    course_branch VARCHAR(50),
    mark12 INT CHECK (mark12 >= 0),
    pass VARCHAR(100) NOT NULL,
    address VARCHAR(255)
);

-- 🧮 Student Result Table
CREATE TABLE result (
    reg BIGINT PRIMARY KEY,
    mark1 INT,
    mark2 INT,
    mark3 INT,
    mark4 INT,
    mark5 INT,
    mark6 INT,
    mark7 INT,
    mark8 INT,
    FOREIGN KEY (reg) REFERENCES details(reg_no)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);


-- ==============================
-- 👨‍🏫 USER DATABASE (Teachers/Staff)
-- ==============================
CREATE DATABASE IF NOT EXISTS user;
USE user;

-- 🧾 User Details Table
CREATE TABLE details (
    id BIGINT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    qualifi VARCHAR(100),
    branch VARCHAR(50),
    exp VARCHAR(20),
    gender VARCHAR(6),
    address VARCHAR(255),
    pass VARCHAR(100) NOT NULL
);

-- 💰 Salary Table
CREATE TABLE salary (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,          -- changed to BIGINT to match FK type
    month VARCHAR(20),
    amount DECIMAL(10,2),
    FOREIGN KEY (user_id) REFERENCES details(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);


-- ==============================
-- 🧑‍💼 ADMIN DATABASE
-- ==============================
CREATE DATABASE IF NOT EXISTS adminn;
USE adminn;

-- 📋 Admin Details Table
CREATE TABLE details (
    id BIGINT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    post VARCHAR(100),
    exp VARCHAR(20),
    gender VARCHAR(6),
    address VARCHAR(255),
    pass VARCHAR(100) NOT NULL
);

-- 💰 Admin Salary Table
CREATE TABLE salary (
    id INT AUTO_INCREMENT PRIMARY KEY,
    admin_id BIGINT,         -- changed to BIGINT for FK match
    month VARCHAR(20),
    amount DECIMAL(10,2),
    FOREIGN KEY (admin_id) REFERENCES details(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);
