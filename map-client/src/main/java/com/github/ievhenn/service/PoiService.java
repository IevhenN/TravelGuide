package com.github.ievhenn.service;

import com.github.ievhenn.client.PoiClient;
import com.github.ievhenn.dto.poi.PoiRequest;
import com.github.ievhenn.dto.poi.ExternalPoiResponse;
import com.github.ievhenn.mapper.BboxMapper;
import com.github.ievhenn.mapper.PoiMapper;
import com.github.ievhenn.model.Poi;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PoiService {
    private final PoiClient poiClient;

    public List<Poi> getPoi(PoiRequest request) {
        List<ExternalPoiResponse> externalPois = poiClient.getPoiByBbox(BboxMapper.toBbox(request));
        return externalPois.stream().map(PoiMapper::toPoi).collect(Collectors.toList());

    }
}
