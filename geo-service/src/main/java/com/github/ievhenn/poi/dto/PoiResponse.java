package com.github.ievhenn.poi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PoiResponse {
    private String name;
    private double lat;
    private double lon;
}
