--liquibase formatted sql

--changeset setping:004-create-client-table
CREATE TABLE client (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    full_name VARCHAR NOT NULL,
    citizenship VARCHAR NOT NULL,
    client_type VARCHAR NOT NULL,
    document_number VARCHAR NOT NULL,
    document_series VARCHAR NOT NULL,
    document_type VARCHAR NOT NULL,
    mdm_code BIGINT NOT NULL
);

ALTER TABLE client ADD CONSTRAINT client_mdm_code_unique UNIQUE (mdm_code);
