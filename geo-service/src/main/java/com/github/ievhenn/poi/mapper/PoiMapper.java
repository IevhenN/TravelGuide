package com.github.ievhenn.poi.mapper;

import com.github.ievhenn.extgeoservice.geoapify.dto.feature.Feature;
import com.github.ievhenn.poi.dto.PoiResponse;
import com.github.ievhenn.poi.model.Poi;

public class PoiMapper {

    public static Poi fromFeature(Feature feature){
        return new Poi(
                feature.getProperties().getName(),
                feature.getGeometry().getCoordinates().getLast(),
                feature.getGeometry().getCoordinates().getFirst()
        );
    }

    public static PoiResponse toPoiDtoResponse(Poi poi){
        return new PoiResponse(
                poi.getName(),
                poi.getLat(),
                poi.getLon()
        );
    }
}
