package com.github.ievhenn.common.config;

import com.github.ievhenn.osm.client.OsmRestClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class ClientBeens {
    @Bean
    OsmRestClient osmRestClient (){
        return new OsmRestClient(RestClient.builder()
                .baseUrl("https://taginfo.openstreetmap.org/")
                .build());
    }
}
