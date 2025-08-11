package com.github.ievhenn.poi.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Bbox {
    private double maxLat;
    private double minLat;
    private double minLon;
    private double maxLon;
}
