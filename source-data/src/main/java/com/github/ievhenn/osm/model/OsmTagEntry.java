package com.github.ievhenn.osm.model;

import lombok.Data;

@Data
public class OsmTagEntry {
    private String key;
    private int count_all;
    private float count_all_fraction;
    private int count_nodes;
    private float count_nodes_fraction;
    private int count_ways;
    private float count_ways_fraction;
    private int count_relations;
    private float count_relations_fraction;
    private int values_all;
    private int users_all;
    private boolean in_wiki;
    private int projects;
}
