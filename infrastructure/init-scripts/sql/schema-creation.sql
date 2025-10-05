CREATE USER kdg WITH PASSWORD 'kdg';
CREATE DATABASE kdg;
GRANT ALL PRIVILEGES ON DATABASE kdg TO kdg;

\c kdg kdg;
CREATE SCHEMA IF NOT EXISTS kdg_orders;
CREATE SCHEMA IF NOT EXISTS kdg_restaurants;


CREATE TABLE kdg_orders.customers (
                                      uuid UUID PRIMARY KEY,
                                      owner UUID NOT NULL,
                                      balance NUMERIC(19, 2) NOT NULL
);



CREATE TABLE kdg_restaurants.opening_hours (
                                              id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                                              open_time TIME NOT NULL,
                                              close_time TIME NOT NULL
);


CREATE TABLE kdg_restaurants.addresses (
                                        id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                                        street VARCHAR(255) NOT NULL,
                                        city VARCHAR(100) NOT NULL,
                                        postal_code VARCHAR(20) NOT NULL
);

CREATE TABLE kdg_restaurants.restaurants (
                                             id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                                             name VARCHAR(255) NOT NULL,
                                             address_id UUID REFERENCES kdg_restaurants.addresses(id),
                                             email VARCHAR(255),
                                             image_url VARCHAR(255),
                                             cuisine_type VARCHAR(50),
                                             preparation_time_in_minutes INT,
                                             opening_hours_id UUID REFERENCES kdg_restaurants.opening_hours(id),
                                             price_range_date TIMESTAMP NOT NULL,
                                             price_range VARCHAR(20) NOT NULL
);


CREATE TABLE kdg_restaurants.restaurant_events (
                                                  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                                                  restaurant_id UUID NOT NULL REFERENCES kdg_restaurants.restaurants(id) ON DELETE CASCADE,
                                                  event_type VARCHAR(50) NOT NULL,
                                                  event_date TIMESTAMP NOT NULL,
                                                  price_range VARCHAR(20) NOT NULL,
                                                  data TEXT
);


INSERT INTO kdg_restaurants.addresses (id, street, city, postal_code, country) VALUES
                                                                        ('11111111-1111-1111-1111-111111111111', 'Main Street 1', 'Brussels', '1000', 'Belgium'),
                                                                        ('22222222-2222-2222-2222-222222222222', 'Market Avenue 5', 'Antwerp', '2000', 'Belgium');


INSERT INTO kdg_restaurants.opening_hours (id, opening_time, closing_time, day_of_week) VALUES
                                                                          ('aaaaaaa1-aaaa-aaaa-aaaa-aaaaaaaaaaa1', '10:00', '22:00', 1),
                                                                          ('bbbbbbb2-bbbb-bbbb-bbbb-bbbbbbbbbbb2', '11:00', '23:00', 4);


INSERT INTO kdg_restaurants.restaurants
(id, name, address_id, email, image_url, cuisine_type, preparation_time_in_minutes, opening_hours_id, price_range, price_range_date)
VALUES
    ('10000000-0000-0000-0000-000000000001', 'Pasta Palace',
     '11111111-1111-1111-1111-111111111111',
     'info@pastapalace.be', 'https://example.com/pasta.jpg', 'ITALIAN', 30,
     'aaaaaaa1-aaaa-aaaa-aaaa-aaaaaaaaaaa1', 'REGULAR', NOW()),

    ('20000000-0000-0000-0000-000000000002', 'Sushi Corner',
     '22222222-2222-2222-2222-222222222222',
     'contact@sushicorner.be', 'https://example.com/sushi.jpg', 'JAPANESE', 25,
     'bbbbbbb2-bbbb-bbbb-bbbb-bbbbbbbbbbb2', 'CHEAP', NOW());




