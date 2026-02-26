package com.github.ievhenn.poi.mapper;

import com.github.ievhenn.extgeoservice.common.TypePoiRequest;
import com.github.ievhenn.extgeoservice.geoapify.dto.GeoapifyPoiRequest;
import com.github.ievhenn.poi.dto.PoiRequest;
import com.github.ievhenn.poi.model.PoiFilter;

import java.util.ArrayList;

public class PoiFilterMapper {
    public static PoiFilter fromPoiRequest(PoiRequest request) {
        return new PoiFilter(TypePoiRequest.ByBbox, request.getBbox(),new ArrayList<>());
    }

    public static GeoapifyPoiRequest toGeoapifyPoiRequest(PoiFilter filter) {
        return new GeoapifyPoiRequest(filter.getBbox());
    }
}
