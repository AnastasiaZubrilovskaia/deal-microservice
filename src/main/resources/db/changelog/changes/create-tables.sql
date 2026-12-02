--liquibase formatted sql

--changeset deal:create-credit
CREATE TABLE credit (
    credit_id        UUID PRIMARY KEY,
    amount           DECIMAL(19, 2) NOT NULL,
    term             INT            NOT NULL,
    monthly_payment  DECIMAL(19, 2) NOT NULL,
    rate             DECIMAL(19, 2) NOT NULL,
    psk              DECIMAL(19, 2) NOT NULL,
    payment_schedule JSONB          NOT NULL,
    insurance_enabled BOOLEAN       NOT NULL,
    salary_client    BOOLEAN        NOT NULL
);

--changeset deal:create-client
CREATE TABLE client (
    client_id   UUID PRIMARY KEY,
    last_name   VARCHAR(255) NOT NULL,
    first_name  VARCHAR(255) NOT NULL,
    middle_name VARCHAR(255),
    birth_date  DATE         NOT NULL,
    email       VARCHAR(255) NOT NULL,
    passport_id JSONB        NOT NULL
);

--changeset deal:create-statement
CREATE TABLE statement (
    statement_id  UUID PRIMARY KEY,
    client_id     UUID        NOT NULL REFERENCES client (client_id),
    credit_id     UUID REFERENCES credit (credit_id),
    status        VARCHAR(32) NOT NULL,
    creation_date TIMESTAMP   NOT NULL,
    applied_offer JSONB,
    sign_date     TIMESTAMP,
    ses_code      VARCHAR(64),
    status_history JSONB      NOT NULL
);
