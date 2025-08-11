package com.github.ievhenn.geoservice.geoapify.dto;

import com.github.ievhenn.geoservice.geoapify.dto.feature.Feature;
import lombok.Data;

import java.util.List;

@Data
public class GeoapifyPoiResponse {
    private String type;
    private List<Feature> features;
}
