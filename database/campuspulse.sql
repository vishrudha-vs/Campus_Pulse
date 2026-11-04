CREATE DATABASE IF NOT EXISTS campuspulse;

USE campuspulse;

CREATE TABLE IF NOT EXISTS events (
    event_id INT PRIMARY KEY AUTO_INCREMENT,
    event_name VARCHAR(150) NOT NULL,
    event_date DATE,
    venue VARCHAR(150),
    description VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS registrations (
    registration_id INT PRIMARY KEY AUTO_INCREMENT,
    event_id INT NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(120) NOT NULL,
    phone VARCHAR(15) NOT NULL,
    category VARCHAR(50) NOT NULL,
    institution VARCHAR(150),
    department VARCHAR(100),
    year_of_study VARCHAR(30),
    designation VARCHAR(100),
    registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (event_id) REFERENCES events(event_id)
);

INSERT INTO events (event_name, event_date, venue, description)
VALUES
('AI and GenAI Workshop', '2026-11-15', 'REC Campus', 'AI and Generative AI Workshop'),
('Technical Symposium', '2026-11-20', 'REC Campus', 'Technical Symposium'),
('Coding Competition', '2026-11-25', 'REC Campus', 'Programming Competition');