INSERT IGNORE INTO user_credentials (username, email, password, mobile_number, security_question, security_answer, role) 
VALUES ('user', 'user@gmail.com', '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG', '1234567890', 'Birthplace', 'Jaysingpur', 'ROLE_USER');

INSERT IGNORE INTO user_credentials (username, email, password, role) 
VALUES ('admin', 'admin@gmail.com', '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG', 'ROLE_ADMIN');
