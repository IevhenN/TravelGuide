package com.github.ievhenn.osm.model;

import lombok.Data;

import java.time.Instant;
import java.util.List;

@Data
public class OsmTagResponse {
    private String url;
    private Instant data_until;
    private int page;
    private int rp;
    private int total;
    private List<OsmTagEntry> data;
}
