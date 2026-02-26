package com.github.ievhenn.client;

import com.github.ievhenn.dto.poi.ExternalPoiRequest;
import com.github.ievhenn.dto.poi.ExternalPoiResponse;
import com.github.ievhenn.model.Bbox;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.client.RestClient;

import java.util.List;

@RequiredArgsConstructor
@Slf4j
public class PoiClientDefault implements PoiClient {
    private static final ParameterizedTypeReference<List<ExternalPoiResponse>> POINTRESPONSE_LIST_TYPE
            = new ParameterizedTypeReference<>() {};

    private final RestClient restClient;

    @Override
    public List<ExternalPoiResponse> getPoiByBbox(Bbox bbox) {
        ExternalPoiRequest bodyRequest = new ExternalPoiRequest(bbox);
        log.info("request {}", bodyRequest);
        List<ExternalPoiResponse> body = restClient.post().uri(uriBuilder -> uriBuilder.path("/poi").build())
                .body(bodyRequest)
                .retrieve()
                .body(POINTRESPONSE_LIST_TYPE);
        log.info("response size {}", body.size());
        log.debug("response size {}", body);
        return body;
    }

}
