create database complaint_db;
use complaint_db;
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(10) NOT NULL DEFAULT 'USER'
);
INSERT INTO users (name, email, password, role)
VALUES ('Admin', 'admin@gmail.com', 'admin123', 'ADMIN');
SELECT * FROM users;

CREATE TABLE complaints (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    title VARCHAR(150) NOT NULL,
    description TEXT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'Pending',
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,   /*This column automatically stores the date and time when a complaint is submitted.*/
    FOREIGN KEY (user_id) REFERENCES users(id)
);
INSERT INTO complaints (user_id, title, description)
VALUES (1, 'Wi-Fi Problem', 'Wi-Fi is not working in Hostel B');
SELECT * FROM complaints;
SELECT id, name, email, role
FROM users;
SELECT c.id, u.name, c.title, c.status
FROM complaints c
JOIN users u ON c.user_id = u.id;
