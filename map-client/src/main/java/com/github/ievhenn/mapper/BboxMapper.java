package com.github.ievhenn.mapper;

import com.github.ievhenn.dto.poi.PoiRequest;
import com.github.ievhenn.model.Bbox;

public class BboxMapper {
    public static Bbox toBbox(PoiRequest request){
        return new Bbox(
                request.getNorth(),
                request.getSouth(),
                request.getWest(),
                request.getEast());
    }
}
