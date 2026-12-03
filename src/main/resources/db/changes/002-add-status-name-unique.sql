--liquibase formatted sql

--changeset setping:002-add-status-name-unique
ALTER TABLE account_status ADD CONSTRAINT status_name_unique UNIQUE (name);