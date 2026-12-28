--liquibase formatted sql

--changeset setping:008-client-dates-with-time-zone
ALTER TABLE client ALTER COLUMN created_at TYPE TIMESTAMPTZ;
ALTER TABLE client ALTER COLUMN updated_at TYPE TIMESTAMPTZ;