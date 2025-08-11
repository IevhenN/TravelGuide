package com.github.ievhenn.dto.poi;

import com.github.ievhenn.model.Bbox;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ExternalPoiRequest {
    private Bbox bbox;
}
