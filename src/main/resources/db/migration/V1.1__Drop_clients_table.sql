-- Migration: Drop clients table and related structures
-- Version: V1.1
-- Description: Drops clients table, indexes, and enum types (ROLLBACK MIGRATION)

-- Drop indexes first
DROP INDEX IF EXISTS idx_clients_city;
DROP INDEX IF EXISTS idx_clients_identity_number;
DROP INDEX IF EXISTS idx_clients_passport_number;
DROP INDEX IF EXISTS idx_clients_passport_series;
DROP INDEX IF EXISTS idx_clients_first_name;
DROP INDEX IF EXISTS idx_clients_last_name;

-- Drop the clients table
DROP TABLE IF EXISTS clients;

-- Drop enum types
DROP TYPE IF EXISTS citizenship_enum;
DROP TYPE IF EXISTS city_enum;

