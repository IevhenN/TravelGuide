package com.github.ievhenn.geoservice;

import com.github.ievhenn.poi.model.Poi;
import com.github.ievhenn.poi.model.PoiFilter;

import java.util.List;

public interface PoiClient {
    List<Poi> getPois(PoiFilter filter);
}
