--liquibase formatted sql

-- employee table :
CREATE TABLE employee (
    id BIGSERIAL PRIMARY KEY,
    employee_id VARCHAR(100) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    department VARCHAR(100) NOT NULL,
    role VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_by BIGINT,
    updated_by BIGINT
);

-- timesheet_entry table :
CREATE TABLE timesheet_entry (
    id BIGSERIAL PRIMARY KEY,
    timesheet_entry_id VARCHAR(100) NOT NULL UNIQUE,
    work_date DATE NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    shift_duration INTEGER NOT NULL,
    description TEXT,
    employee_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_by BIGINT,
    updated_by BIGINT,
    FOREIGN KEY(employee_id) REFERENCES employee(id)
);

-- Document table :
CREATE TABLE document (
    id BIGSERIAL PRIMARY KEY,
    file_name VARCHAR(255) NOT NULL,
    content_type VARCHAR(100) NOT NULL,
    storage_path VARCHAR(500) NOT NULL,
    bytes_size BIGINT,
    uploaded_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    employee_id BIGINT NOT NULL,
    timesheet_entry_id BIGINT,
    FOREIGN KEY(employee_id) REFERENCES employee(id),
    FOREIGN KEY(timesheet_entry_id) REFERENCES timesheet_entry(id)
);
