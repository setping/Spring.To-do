--liquibase formatted sql

--changeset setping:001-create-account-status-table
CREATE TABLE account_status (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    description VARCHAR NOT NULL
);