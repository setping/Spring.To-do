--liquibase formatted sql

--changeset setping:005-create-account-table
CREATE TABLE account (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    status_id INT NOT NULL REFERENCES account_status(id),
    client_id UUID NOT NULL REFERENCES client(id),
    account_type VARCHAR NOT NULL,
    currency_code VARCHAR(3) NOT NULL CHECK (currency_code ~ '^[A-Z]{3}$')
);
