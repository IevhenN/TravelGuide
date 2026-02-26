package com.github.ievhenn.extgeoservice.geoapify.dto.feature;

import lombok.Data;

@Data
public class Datasource {
    private String sourcename;
    private String attribution;
    private String license;
    private String url;
    private Raw raw;
}
