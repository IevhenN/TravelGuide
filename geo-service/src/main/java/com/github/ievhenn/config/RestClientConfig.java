package com.github.ievhenn.config;

import com.github.ievhenn.extgeoservice.geoapify.GeoapifyClient;
import com.github.ievhenn.extgeoservice.repository.GeoServiceCategoryRepository;
import com.github.ievhenn.extgeoservice.repository.GeoServiceRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean
    public GeoapifyClient geoapifyClient(
            GeoServiceRepository geoServiceRepository,
            GeoServiceCategoryRepository geoServiceCategoryRepository,
            @Value("${geoapify.api.url}") String baseUrl,
            @Value("${geoapify.api.key}") String apiKey) {

        RestClient restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("Content-Type", "application/json")
                .build();

        return new GeoapifyClient(
                apiKey,
                restClient,
                geoServiceRepository,
                geoServiceCategoryRepository);
    }
}
