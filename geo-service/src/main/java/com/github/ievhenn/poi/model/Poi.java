package com.github.ievhenn.poi.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Poi {
    private String name;
    private double lat;
    private double lon;
}
