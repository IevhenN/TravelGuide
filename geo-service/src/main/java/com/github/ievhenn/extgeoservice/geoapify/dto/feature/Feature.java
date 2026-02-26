package com.github.ievhenn.extgeoservice.geoapify.dto.feature;

import lombok.Data;

@Data
public class Feature {
    private String type;
    private Properties properties;
    private Geometry geometry;
}
