CREATE DATABASE IF NOT EXISTS roadcare_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE roadcare_db;

CREATE TABLE IF NOT EXISTS users (
    user_id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(120) NOT NULL,
    email VARCHAR(180) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role ENUM('ADMIN', 'OWNER') NOT NULL DEFAULT 'OWNER',
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS vehicles (
    vehicle_id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    owner_id BIGINT UNSIGNED NOT NULL,
    vehicle_type ENUM('MOTORCYCLE', 'CAR', 'SUV', 'VAN', 'BUS', 'TRUCK') NOT NULL,
    plate_number VARCHAR(30) NOT NULL UNIQUE,
    brand VARCHAR(80) NOT NULL,
    model VARCHAR(80) NOT NULL,
    vehicle_year SMALLINT UNSIGNED NULL,
    current_mileage DECIMAL(12,1) NOT NULL DEFAULT 0.0,
    notes TEXT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_vehicles_owner
        FOREIGN KEY (owner_id) REFERENCES users(user_id)
        ON DELETE CASCADE,
    CONSTRAINT chk_vehicle_mileage CHECK (current_mileage >= 0)
);

CREATE TABLE IF NOT EXISTS maintenance_schedules (
    schedule_id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    vehicle_id BIGINT UNSIGNED NOT NULL,
    service_name VARCHAR(120) NOT NULL,
    interval_days INT UNSIGNED NULL,
    interval_km DECIMAL(12,1) NULL,
    next_due_date DATE NULL,
    next_due_mileage DECIMAL(12,1) NULL,
    status ENUM('UPCOMING', 'COMPLETED', 'CANCELLED') NOT NULL DEFAULT 'UPCOMING',
    notes TEXT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_schedules_vehicle
        FOREIGN KEY (vehicle_id) REFERENCES vehicles(vehicle_id)
        ON DELETE CASCADE,
    CONSTRAINT chk_schedule_interval_days CHECK (interval_days IS NULL OR interval_days > 0),
    CONSTRAINT chk_schedule_interval_km CHECK (interval_km IS NULL OR interval_km > 0),
    CONSTRAINT chk_schedule_due_mileage CHECK (next_due_mileage IS NULL OR next_due_mileage >= 0)
);

CREATE TABLE IF NOT EXISTS maintenance_records (
    maintenance_id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    vehicle_id BIGINT UNSIGNED NOT NULL,
    schedule_id BIGINT UNSIGNED NULL,
    service_name VARCHAR(120) NOT NULL,
    description TEXT NULL,
    service_date DATE NOT NULL,
    odometer_reading DECIMAL(12,1) NOT NULL,
    service_provider VARCHAR(150) NULL,
    cost DECIMAL(12,2) NOT NULL DEFAULT 0.00,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_records_vehicle
        FOREIGN KEY (vehicle_id) REFERENCES vehicles(vehicle_id)
        ON DELETE CASCADE,
    CONSTRAINT fk_records_schedule
        FOREIGN KEY (schedule_id) REFERENCES maintenance_schedules(schedule_id)
        ON DELETE SET NULL,
    CONSTRAINT chk_record_odometer CHECK (odometer_reading >= 0),
    CONSTRAINT chk_record_cost CHECK (cost >= 0)
);

CREATE TABLE IF NOT EXISTS expenses (
    expense_id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    vehicle_id BIGINT UNSIGNED NOT NULL,
    category ENUM('FUEL', 'INSURANCE', 'REGISTRATION', 'TOLL', 'PARKING', 'OTHER') NOT NULL,
    amount DECIMAL(12,2) NOT NULL,
    expense_date DATE NOT NULL,
    description VARCHAR(500) NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_expenses_vehicle
        FOREIGN KEY (vehicle_id) REFERENCES vehicles(vehicle_id)
        ON DELETE CASCADE,
    CONSTRAINT chk_expense_amount CHECK (amount >= 0)
);

CREATE INDEX idx_vehicles_owner ON vehicles(owner_id);
CREATE INDEX idx_schedule_due_date ON maintenance_schedules(next_due_date, status);
CREATE INDEX idx_records_vehicle_date ON maintenance_records(vehicle_id, service_date);
CREATE INDEX idx_expenses_vehicle_date ON expenses(vehicle_id, expense_date);

-- Maintenance record costs are stored in maintenance_records.cost.
-- Other costs (fuel, insurance, toll, etc.) are stored in expenses.amount.
-- Reports should add both sources to avoid counting maintenance costs twice.
