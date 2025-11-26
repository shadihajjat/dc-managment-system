
DROP TABLE IF EXISTS user;

-- 2. Delete the specific failed entry from Flyway's history table.
--    This tells Flyway to pretend version 1 was never attempted.
DELETE FROM flyway_schema_history WHERE version = '1';
CREATE TABLE users(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL ,
    pwd VARCHAR(255) NOT NULL ,
    email VARCHAR(255) UNIQUE NOT NULL ,
    phone VARCHAR(255) UNIQUE NOT NULL ,
    createdAt DATE,
    updatedAt DATE
);