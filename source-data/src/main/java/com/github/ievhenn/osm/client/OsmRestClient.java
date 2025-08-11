package com.github.ievhenn.osm.client;

import com.github.ievhenn.osm.model.OsmTagResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.client.RestClient;

@RequiredArgsConstructor
public class OsmRestClient implements OsmRest{
    private final RestClient restClient;

    @Override
    public OsmTagResponse getAllKeyTags() {
        return this.restClient
                .get()
//                .uri("https://taginfo.openstreetmap.org/api/4/keys/all")
                .uri("https://taginfo.openstreetmap.org/api/4/keys/all?page=1&rp=10&filter=in_wiki&sortname=key&sortorder=asc")
                .retrieve()
                .body(OsmTagResponse.class);
    }
}
