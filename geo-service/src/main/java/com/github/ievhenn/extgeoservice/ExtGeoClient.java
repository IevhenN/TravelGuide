package com.github.ievhenn.extgeoservice;

import com.github.ievhenn.poi.model.Poi;
import com.github.ievhenn.poi.model.PoiFilter;

import java.util.List;

public interface ExtGeoClient {
    List<Poi> getPois(PoiFilter filter);
}
