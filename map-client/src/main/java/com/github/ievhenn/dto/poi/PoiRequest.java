package com.github.ievhenn.dto.poi;

import lombok.Data;

@Data
public class PoiRequest {
    private double north;
    private double south;
    private double east;
    private double west;
}

