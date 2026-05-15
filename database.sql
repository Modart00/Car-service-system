CREATE DATABASE IF NOT EXISTS vehicle_service_db;

USE vehicle_service_db;

CREATE TABLE customers (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    phone VARCHAR(20),
    email VARCHAR(100)
);

CREATE TABLE mechanics (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    specialization VARCHAR(50),
    salary DOUBLE
);

CREATE TABLE vehicles (
    id INT PRIMARY KEY AUTO_INCREMENT,
    plate VARCHAR(20) UNIQUE NOT NULL,
    brand VARCHAR(50),
    model VARCHAR(50),
    production_year INT,
    customer_id INT,

    FOREIGN KEY (customer_id)
    REFERENCES customers(id)
);

CREATE TABLE service_records (
    id INT PRIMARY KEY AUTO_INCREMENT,
    customer_id INT,
    vehicle_id INT,
    mechanic_id INT,
    problem TEXT,
    service_date DATE,
    status VARCHAR(30),
    price DOUBLE,

    FOREIGN KEY (customer_id)
    REFERENCES customers(id),

    FOREIGN KEY (vehicle_id)
    REFERENCES vehicles(id),

    FOREIGN KEY (mechanic_id)
    REFERENCES mechanics(id)
);