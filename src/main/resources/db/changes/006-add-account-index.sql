--liquibase formatted sql

--changeset setping:006-add-account-index
CREATE INDEX account_status_id_index ON account (status_id);

CREATE INDEX account_client_id_index ON account (client_id);
