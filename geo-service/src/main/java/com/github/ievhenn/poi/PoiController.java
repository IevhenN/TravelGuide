package com.github.ievhenn.poi;

import com.github.ievhenn.poi.dto.PoiRequest;
import com.github.ievhenn.poi.dto.PoiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
@RequiredArgsConstructor
public class PoiController {
    private final PoiService poiService;
    @PostMapping("poi")
    public List<PoiResponse> getPoi(@RequestBody PoiRequest request){
        return poiService.getPoi(request);
    }
}
