package com.github.ievhenn.geoservice.geoapify.dto.feature;

import lombok.Data;

@Data
public class Datasource {
    private String sourcename;
    private String attribution;
    private String license;
    private String url;
    private Raw raw;
}
