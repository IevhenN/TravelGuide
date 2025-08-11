CREATE TABLE geo.user_categories(
    id SERIAL PRIMARY KEY,
    basic_categories_id INT NOT NULL UNIQUE REFERENCES geo.basic_categories(id) ON DELETE CASCADE,
    UNIQUE(basic_categories_id)
);