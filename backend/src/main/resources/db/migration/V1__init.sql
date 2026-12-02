CREATE TABLE departments (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    cost_center VARCHAR(100) NOT NULL UNIQUE,
    monthly_budget NUMERIC(10,2) NOT NULL CHECK ( monthly_budget >= 0 )
);

CREATE TABLE software_licenses (
    id BIGSERIAL PRIMARY KEY,
    department_id BIGINT NOT NULL REFERENCES departments(id),
    vendor_name VARCHAR(100) NOT NULL,
    product_name VARCHAR(100) NOT NULL,
    created_on timestamptz NOT NULL DEFAULT now(),
    renewal_date DATE NOT NULL,
    days_notice INTEGER NOT NULL CHECK ( days_notice >= 0 ),
    billing_cycle VARCHAR(100) NOT NULL CHECK ( billing_cycle IN ('MONTHLY', 'YEARLY') ),
    number_of_seats INTEGER NOT NULL CHECK ( number_of_seats > 0 ),
    cost_per_seat NUMERIC(10,2) NOT NULL CHECK ( cost_per_seat >= 0 )
);

CREATE TABLE license_assignments (
    id BIGSERIAL PRIMARY KEY,
    license_id BIGINT REFERENCES software_licenses(id),
    employee_name VARCHAR(100) NOT NULL,
    employee_email VARCHAR(100) NOT NULL,
    assigned_on DATE NOT NULL,
    revoked_on DATE NOT NULL
);


CREATE INDEX idx_software_licenses_department_id
    ON software_licenses(department_id);
-- verhindert komplettes Tabellen scannen, wenn man nach allen Lizenzen eines Departments sucht

CREATE INDEX idx_license_assignments_license_id
    ON license_assignments(license_id);
-- beschleunigt das Zählen belegter Seats pro Lizenz & das Laden aller Assignments einer Software

CREATE UNIQUE INDEX uq_active_license_assignment
    ON license_assignments (license_id, employee_email)
    WHERE revoked_on IS NULL;
-- verhindert, dass derselbe Mitarbeiter dieselbe Lizenz doppelt besitzt