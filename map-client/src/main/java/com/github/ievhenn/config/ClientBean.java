package com.github.ievhenn.config;

import com.github.ievhenn.client.CategoryClientDefault;
import com.github.ievhenn.client.PoiClientDefault;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class ClientBean {

    @Bean
    public PoiClientDefault poiClient(
            @Value("${client.poi.url}") String baseUrl
    ) {
        return new PoiClientDefault(RestClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("Content-Type", "application/json")
                .build());
    }

    @Bean
    public CategoryClientDefault categoryClient(
            @Value("${client.category.url}") String baseUrl
    ) {
        return new CategoryClientDefault(RestClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("Content-Type", "application/json")
                .build());
    }
}
