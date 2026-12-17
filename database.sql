
CREATE DATABASE bankSystem;

USE bankSystem;


-- 1. Signup Table

CREATE TABLE signup (
    form_no VARCHAR(30),
    name VARCHAR(30),
    father_name VARCHAR(30),
    DOB VARCHAR(30),
    gender VARCHAR(30),
    email VARCHAR(40),
    marital_status VARCHAR(30),
    address VARCHAR(60),
    city VARCHAR(30),
    pincode VARCHAR(30),
    state VARCHAR(50)
);

SELECT * FROM signup;


-- 2. Signup Two Table

CREATE TABLE signuptwo (
    form_no VARCHAR(30),
    religion VARCHAR(30),
    category VARCHAR(30),
    income VARCHAR(30),
    education VARCHAR(30),
    email VARCHAR(50),
    occupation VARCHAR(60),
    pan VARCHAR(30),
    aadhar VARCHAR(30),
    senior_citizen VARCHAR(20),
    existing_account VARCHAR(30)
);

SELECT * FROM signuptwo;


-- 3. Signup Three Table

CREATE TABLE signupthree (
    form_no VARCHAR(30),
    account_Type VARCHAR(40),
    card_number VARCHAR(30),
    pin VARCHAR(30),
    facility VARCHAR(200)
);

SELECT * FROM signupthree;


-- 4. Login Table

CREATE TABLE login (
    form_no VARCHAR(30),
    card_number VARCHAR(50),
    pin VARCHAR(30)
);

SELECT * FROM login;


-- 5. Bank Table

CREATE TABLE bank (
    pin VARCHAR(10),
    date VARCHAR(50),
    type VARCHAR(20),
    amount VARCHAR(20)
);

SELECT * FROM bank;
