--liquibase formatted sql

--changeset setping:003-insert-default-statuses runAlways:true
INSERT INTO account_status (name, description) VALUES ('NEW', 'Счёт создан в БД') ON CONFLICT (name) DO UPDATE SET description = EXCLUDED.description;

INSERT INTO account_status (name, description) VALUES ('IN_CREATION', 'Запрос на создание счета был отправлен в смежную систему') ON CONFLICT (name) DO UPDATE SET description = EXCLUDED.description;

INSERT INTO account_status (name, description) VALUES ('CREATED', 'Счёт создан в смежной системе') ON CONFLICT (name) DO UPDATE SET description = EXCLUDED.description;

INSERT INTO account_status (name, description) VALUES ('CANCELLED', 'Счёт аннулирован') ON CONFLICT (name) DO UPDATE SET description = EXCLUDED.description;

INSERT INTO account_status (name, description) VALUES ('CLOSED', 'Счёт закрыт') ON CONFLICT (name) DO UPDATE SET description = EXCLUDED.description;