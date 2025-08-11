package com.github.ievhenn.controller;

import com.github.ievhenn.dto.poi.PoiResponse;
import com.github.ievhenn.dto.poi.PoiRequest;
import com.github.ievhenn.mapper.PoiMapper;
import com.github.ievhenn.service.PoiService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("map")
@RequiredArgsConstructor
public class PoiController {
    private final PoiService poiService;
    @PostMapping("places")
    public List<PoiResponse> getPois(@RequestBody PoiRequest request){
          return poiService.getPoi(request).stream().map(PoiMapper::toPoiResponse).collect(Collectors.toList());
    }
}
