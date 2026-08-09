CREATE DATABASE IF NOT EXISTS candidate_management_db;
USE candidate_management_db;

CREATE TABLE candidate (
    candidate_id VARCHAR(50) PRIMARY KEY,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    birth_date INT,
    address VARCHAR(255),
    phone VARCHAR(20),
    email VARCHAR(100),
    candidate_type INT,
    
    exp_in_year INT NULL,
    pro_skill VARCHAR(255) NULL,
    
    graduation_date INT NULL,
    graduation_rank VARCHAR(50) NULL,
    education VARCHAR(255) NULL,
    
    majors VARCHAR(255) NULL,
    semester INT NULL,
    university_name VARCHAR(255) NULL
);
