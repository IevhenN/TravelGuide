package com.github.ievhenn.dto.poi;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PoiResponse {
    private String name;
    private double lat;
    private double lon;
}
