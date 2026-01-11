-- Create databases for all microservices
-- Note: 'smartcare_root_db' is created by POSTGRES_DB environment variable

-- Check and create patient_db
SELECT 'CREATE DATABASE patient_db'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'patient_db')\gexec

-- Check and create doctor_db
SELECT 'CREATE DATABASE doctor_db'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'doctor_db')\gexec

-- Check and create appointment_db
SELECT 'CREATE DATABASE appointment_db'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'appointment_db')\gexec

-- Check and create emr_db
SELECT 'CREATE DATABASE emr_db'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'emr_db')\gexec

-- Check and create pharmacy_db
SELECT 'CREATE DATABASE pharmacy_db'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'pharmacy_db')\gexec

-- Check and create lab_db
SELECT 'CREATE DATABASE lab_db'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'lab_db')\gexec

-- Check and create billing_db
SELECT 'CREATE DATABASE billing_db'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'billing_db')\gexec

-- Check and create auth_db
SELECT 'CREATE DATABASE auth_db'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'auth_db')\gexec

-- Check and create reporting_db
SELECT 'CREATE DATABASE reporting_db'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'reporting_db')\gexec
