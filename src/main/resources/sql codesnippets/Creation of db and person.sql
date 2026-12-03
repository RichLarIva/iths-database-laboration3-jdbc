CREATE DATABASE IF NOT EXISTS my_database;
USE my_database;

CREATE TABLE IF NOT EXISTS person (
                                      id INT AUTO_INCREMENT PRIMARY KEY,
                                      first_name VARCHAR(50) NOT NULL,
                                      last_name VARCHAR(50) NOT NULL,
                                      dob DATE,
                                      income DOUBLE
);