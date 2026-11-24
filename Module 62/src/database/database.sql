
DROP DATABASE IF EXISTS currency_converter;

CREATE DATABASE currency_converter;

USE currency_converter;

CREATE TABLE currencies (
                            abbreviation CHAR(3) PRIMARY KEY,
                            name VARCHAR(100) NOT NULL,
                            conversion_rate DECIMAL(15, 6) NOT NULL
);

INSERT INTO currencies (abbreviation, name, conversion_rate)
VALUES
    ('USD', 'US Dollar', 1.000000),
    ('EUR', 'Euro', 0.912659),
    ('GBP', 'British Pound', 0.762106),
    ('JPY', 'Japanese Yen', 159.541845),
    ('CHF', 'Swiss Franc', 0.835721),
    ('AUD', 'Australian Dollar', 1.499589),
    ('CAD', 'Canadian Dollar', 1.424478),
    ('SEK', 'Swedish Krona', 10.229077),
    ('NOK', 'Norwegian Krone', 9.751757);

DROP USER IF EXISTS 'appuser'@'localhost';

CREATE USER 'appuser'@'localhost'
IDENTIFIED BY 'ChangeMe_StrongPassword123!';

GRANT SELECT ON currency_converter.currencies
    TO 'appuser'@'localhost';

