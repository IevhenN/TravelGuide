package com.github.ievhenn.extgeoservice.geoapify.dto;

import com.github.ievhenn.extgeoservice.geoapify.dto.feature.Feature;
import lombok.Data;

import java.util.List;

@Data
public class GeoapifyPoiResponse {
    private String type;
    private List<Feature> features;
}
