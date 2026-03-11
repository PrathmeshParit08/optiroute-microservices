INSERT IGNORE INTO user_credentials (username, email, password, role, mobile_number, security_question, security_answer)
VALUES ('user', 'user@gmail.com', '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG', 'USER', '1234567890', 'Birthplace', 'Jaysingpur');

INSERT IGNORE INTO user_credentials (username, email, password, role, mobile_number, security_question, security_answer)
VALUES ('admin', 'admin@gmail.com', '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG', 'ADMIN', '0987654321', 'Birthplace', 'Pune');
