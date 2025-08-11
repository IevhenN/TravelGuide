package com.github.ievhenn.poi.dto;

import com.github.ievhenn.poi.model.Bbox;
import lombok.Data;

@Data
public class PoiRequest {
    private Bbox bbox;
}
