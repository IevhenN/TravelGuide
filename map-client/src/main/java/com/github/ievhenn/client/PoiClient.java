package com.github.ievhenn.client;

import com.github.ievhenn.dto.poi.ExternalPoiResponse;
import com.github.ievhenn.model.Bbox;

import java.util.List;

public interface PoiClient {
    public List<ExternalPoiResponse> getPoiByBbox(Bbox bbox);
}
