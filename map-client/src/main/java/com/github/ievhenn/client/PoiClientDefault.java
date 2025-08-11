package com.github.ievhenn.client;

import com.github.ievhenn.dto.poi.ExternalPoiRequest;
import com.github.ievhenn.dto.poi.ExternalPoiResponse;
import com.github.ievhenn.model.Bbox;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.client.RestClient;

import java.util.List;

@RequiredArgsConstructor
public class PoiClientDefault implements PoiClient {
    private static final ParameterizedTypeReference<List<ExternalPoiResponse>> POINTRESPONSE_LIST_TYPE
            = new ParameterizedTypeReference<>() {};

    private final RestClient restClient;

    @Override
    public List<ExternalPoiResponse> getPoiByBbox(Bbox bbox) {
        ExternalPoiRequest bodyRequest = new ExternalPoiRequest(bbox);
        return restClient.post().uri(uriBuilder -> uriBuilder.path("/poi").build())
                .body(bodyRequest)
                .retrieve()
                .body(POINTRESPONSE_LIST_TYPE);
    }
}
