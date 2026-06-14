-- ==========================================
-- Admin Table
-- ==========================================

CREATE TABLE IF NOT EXISTS admin (

    id INT AUTO_INCREMENT PRIMARY KEY,

    username VARCHAR(50) NOT NULL UNIQUE,

    password VARCHAR(100) NOT NULL

);

-- ==========================================
-- Users Table
-- ==========================================

CREATE TABLE IF NOT EXISTS users (

    id INT AUTO_INCREMENT PRIMARY KEY,

    name VARCHAR(100) NOT NULL,

    email VARCHAR(100) NOT NULL UNIQUE,

    password VARCHAR(100) NOT NULL,

    phone VARCHAR(20)

);

-- ==========================================
-- Buses Table
-- ==========================================

CREATE TABLE IF NOT EXISTS buses (

    id INT AUTO_INCREMENT PRIMARY KEY,

    bus_number VARCHAR(50) NOT NULL,

    source VARCHAR(100) NOT NULL,

    destination VARCHAR(100) NOT NULL,

    departure_time VARCHAR(20),

    arrival_time VARCHAR(20),

    total_seats INT,

    available_seats INT,

    fare DOUBLE

);

-- ==========================================
-- Bookings Table
-- ==========================================

CREATE TABLE IF NOT EXISTS bookings (

    id INT AUTO_INCREMENT PRIMARY KEY,

    user_id INT,

    bus_id INT,

    seats_booked INT,

    total_amount DOUBLE,

    booking_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE,

    FOREIGN KEY (bus_id)
        REFERENCES buses(id)
        ON DELETE CASCADE

);