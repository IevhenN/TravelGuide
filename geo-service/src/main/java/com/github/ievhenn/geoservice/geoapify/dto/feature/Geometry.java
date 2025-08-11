package com.github.ievhenn.geoservice.geoapify.dto.feature;

import lombok.Data;

import java.util.List;

@Data
public class Geometry {
    private String type;
    private List<Double> coordinates;
}
