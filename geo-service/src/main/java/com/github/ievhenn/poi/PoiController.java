package com.github.ievhenn.poi;

import com.github.ievhenn.poi.dto.PoiRequest;
import com.github.ievhenn.poi.dto.PoiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
@RequiredArgsConstructor
@Slf4j
public class PoiController {
//    private final Logger log = LoggerFactory.getLogger(PoiController.class);
    private final PoiService poiService;
    @PostMapping("poi")
    public List<PoiResponse> getPoi(@RequestBody PoiRequest request, @RequestHeader HttpHeaders header){
        log.info("request {}", request);
        List<PoiResponse> poi = poiService.getPoi(request);
        log.info("response size {}", poi.size());
        log.debug("response size {}", poi);
        return poi;
    }
}
