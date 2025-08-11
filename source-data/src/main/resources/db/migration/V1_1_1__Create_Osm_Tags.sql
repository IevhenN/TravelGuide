CREATE SCHEMA if NOT EXISTS osm;

CREATE TABLE osm.tags(
    id SERIAL PRIMARY KEY,
    key_tag varchar(150) NOT NULL UNIQUE CHECK(LENGTH(key_tag)>0),
    count_all INT NOT NULL DEFAULT 0,
    count_all_fraction REAL NOT NULL DEFAULT 0.0,
    count_nodes INT NOT NULL DEFAULT 0,
    count_nodes_fraction REAL NOT NULL DEFAULT 0.0,
    count_ways INT NOT NULL DEFAULT 0,
    count_ways_fraction REAL NOT NULL DEFAULT 0.0,
    count_relations  INT NOT NULL DEFAULT 0,
    count_relations_fraction REAL NOT NULL DEFAULT 0.0,
    values_all INT NOT NULL DEFAULT 0,
    users_all REAL NOT NULL DEFAULT 0.0,
    in_wiki BOOLEAN DEFAULT FALSE,
    projects INT NOT NULL DEFAULT 0
);