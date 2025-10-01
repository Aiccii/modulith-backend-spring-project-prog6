CREATE USER kdg WITH PASSWORD 'kdg';
CREATE DATABASE kdg;
GRANT ALL PRIVILEGES ON DATABASE kdg TO kdg;

\c kdg kdg;
CREATE SCHEMA kdg_orders;
CREATE SCHEMA kdg_restaurants;


CREATE TABLE kdg_orders.customers (
                                      uuid UUID PRIMARY KEY,
                                      owner UUID NOT NULL,
                                      balance NUMERIC(19, 2) NOT NULL
);



CREATE TABLE kdg_restaurants.restaurants (
                                                     owner UUID PRIMARY KEY,
                                                     balance NUMERIC(19, 2) NOT NULL
);
