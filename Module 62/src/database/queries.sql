USE currency_converter;

SELECT *
FROM currencies;

SELECT *
FROM currencies
WHERE abbreviation = 'EUR';

SELECT COUNT(*) AS number_of_currencies
FROM currencies;

SELECT *
FROM currencies
ORDER BY conversion_rate DESC
    LIMIT 1;

