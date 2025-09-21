-- Migration: Create clients table and related structures
-- Version: V1
-- Description: Creates clients table with all required fields and constraints

-- Create cities enum type
CREATE TYPE city_enum AS ENUM (
    'MINSK',
    'GOMEL',
    'MOGILEV',
    'VITEBSK',
    'GRODNO'
);

-- Create citizenship enum type
CREATE TYPE citizenship_enum AS ENUM (
    'BELARUS',
    'RUSSIA',
    'UKRAINE',
    'POLAND',
    'LITHUANIA',
    'LATVIA',
    'OTHER'
);

-- Create clients table
CREATE TABLE clients (
    id BIGSERIAL PRIMARY KEY,
    last_name VARCHAR(100) NOT NULL,
    first_name VARCHAR(100) NOT NULL,
    middle_name VARCHAR(100) NOT NULL,
    birth_date DATE NOT NULL,
    gender BOOLEAN NOT NULL,
    passport_series VARCHAR(10) NOT NULL,
    passport_number VARCHAR(20) NOT NULL,
    identity_number VARCHAR(20),
    city_of_residence city_enum NOT NULL,
    actual_address VARCHAR(255) NOT NULL,
    home_phone VARCHAR(20),
    mobile_phone VARCHAR(20),
    citizenship citizenship_enum NOT NULL,
    military_obligation BOOLEAN NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create indexes for better performance
CREATE INDEX idx_clients_last_name ON clients(last_name);
CREATE INDEX idx_clients_first_name ON clients(first_name);
CREATE INDEX idx_clients_passport_series ON clients(passport_series);
CREATE INDEX idx_clients_passport_number ON clients(passport_number);
CREATE INDEX idx_clients_identity_number ON clients(identity_number);
CREATE INDEX idx_clients_city ON clients(city_of_residence);
