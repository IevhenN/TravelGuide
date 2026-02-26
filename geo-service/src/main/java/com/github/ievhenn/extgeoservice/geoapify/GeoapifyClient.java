package com.github.ievhenn.extgeoservice.geoapify;

import com.github.ievhenn.category.model.Category;
import com.github.ievhenn.extgeoservice.ExtGeoClient;
import com.github.ievhenn.extgeoservice.common.TypePoiRequest;
import com.github.ievhenn.extgeoservice.entity.GeoServiceCategoryEntity;
import com.github.ievhenn.extgeoservice.entity.GeoServiceEntity;
import com.github.ievhenn.extgeoservice.repository.GeoServiceCategoryRepository;
import com.github.ievhenn.extgeoservice.repository.GeoServiceRepository;
import com.github.ievhenn.poi.mapper.PoiMapper;
import com.github.ievhenn.poi.model.Bbox;
import com.github.ievhenn.extgeoservice.geoapify.dto.GeoapifyPoiResponse;
import com.github.ievhenn.poi.model.Poi;
import com.github.ievhenn.poi.model.PoiFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@RequiredArgsConstructor
public class GeoapifyClient implements ExtGeoClient {

    private final String apiKey;
    private final RestClient restClient;
    private final GeoServiceRepository geoServiceRepository;
    private final GeoServiceCategoryRepository geoServiceCategoryRepository;

    @Override
    public List<Poi> getPois(PoiFilter filter) {

        if (filter.getType() == TypePoiRequest.ByBbox)
            return getPoiByBbox(filter);

        return new ArrayList<>();
    }

    private List<Poi> getPoiByBbox(PoiFilter filter) {

        Bbox bbox = filter.getBbox();

        String filterValue = String.format(Locale.US, "rect:%f,%f,%f,%f",
                bbox.getMinLon(),
                bbox.getMinLat(),
                bbox.getMaxLon(),
                bbox.getMaxLat());

        String categoryString = GetCategoriesByString(filter.getCategories());

        GeoapifyPoiResponse geoapifyPois = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/places")
                        .queryParam("categories", categoryString)
                        .queryParam("filter", filterValue)
                        .queryParam("limit",100)
                        .queryParam("apiKey",apiKey)
                        .build())
                .retrieve()
                .body(GeoapifyPoiResponse.class);

        return geoapifyPois.getFeatures().
                stream().
                map(PoiMapper::fromFeature).toList();
    }

    private String GetCategoriesByString(List<Category> categories) {
        Optional<GeoServiceEntity> optionalGeoapify = geoServiceRepository.findByName("Geoapify");
        if (optionalGeoapify.isEmpty()) {
            return "";
        }
        List<GeoServiceCategoryEntity> geoServiceCategories = getGeoServiceCategories(optionalGeoapify.get(), categories);
        return String.join(
                ",",
                geoServiceCategories.
                        stream().
                        map(GeoServiceCategoryEntity::getName).
                        toList());
    }

    private List<GeoServiceCategoryEntity> getGeoServiceCategories(GeoServiceEntity geoService, List<Category> categories) {
        return geoServiceCategoryRepository.
                findAllByGeoServiceAndBasicCategory_IdIn(
                        geoService,
                        categories.stream().
                                map(Category::getId).
                                toList());
    }
}

