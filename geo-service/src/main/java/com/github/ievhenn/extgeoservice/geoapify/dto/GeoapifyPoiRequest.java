package com.github.ievhenn.extgeoservice.geoapify.dto;

import com.github.ievhenn.poi.model.Bbox;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class GeoapifyPoiRequest {
    private Bbox bbox;
}
