CREATE SCHEMA if NOT EXISTS geo;

CREATE TABLE geo.basic_categories(
    id SERIAL PRIMARY KEY,
    code VARCHAR(150) NOT NULL UNIQUE,
    parent VARCHAR(150)
);

CREATE TABLE geo.basic_category_localizations(
    id SERIAL PRIMARY KEY,
    basic_categories_id INT NOT NULL REFERENCES geo.basic_categories(id) ON DELETE CASCADE,
    language VARCHAR(10) NOT NULL,
    name VARCHAR(50) NOT NULL,
    description TEXT,
    UNIQUE(basic_categories_id,language,name)
);

CREATE TABLE geo.geo_services (
    id SERIAL PRIMARY KEY,
    name VARCHAR(30) NOT NULL UNIQUE
);

CREATE TABLE geo.geo_service_categories(
    id SERIAL PRIMARY KEY,
    geo_services_id INT NOT NULL REFERENCES geo.geo_services(id) ON DELETE CASCADE,
    basic_categories_id INT NOT NULL REFERENCES geo.basic_categories ON DELETE CASCADE,
    name VARCHAR(150) NOT NULL,
    UNIQUE(geo_services_id,basic_categories_id,name)
);

CREATE TABLE geo.categories_mapping (
    id SERIAL PRIMARY KEY,
    basic_categories_id INT NOT NULL REFERENCES geo.basic_categories(id),
    geo_service_categories_id INT NOT NULL REFERENCES geo.geo_service_categories(id),
    UNIQUE(basic_categories_id,geo_service_categories_id)
);

INSERT INTO geo.geo_services (name)
VALUES('Geoapify');