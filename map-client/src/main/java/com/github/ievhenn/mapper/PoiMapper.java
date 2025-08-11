package com.github.ievhenn.mapper;

import com.github.ievhenn.dto.poi.ExternalPoiResponse;
import com.github.ievhenn.dto.poi.PoiResponse;
import com.github.ievhenn.model.Poi;

public class PoiMapper {
    public static Poi toPoi(ExternalPoiResponse response){
        return new Poi(
                response.getName(),
                response.getLat(),
                response.getLon()
        );
    }
    public static PoiResponse toPoiResponse(Poi poi){
        return new PoiResponse(
                poi.getName(),
                poi.getLat(),
                poi.getLon()
        );
    }
}
