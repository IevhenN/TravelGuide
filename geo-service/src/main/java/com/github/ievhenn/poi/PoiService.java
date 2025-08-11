package com.github.ievhenn.poi;

import com.github.ievhenn.category.model.Category;
import com.github.ievhenn.category.utils.CategoryUtil;
import com.github.ievhenn.geoservice.common.TypePoiRequest;
import com.github.ievhenn.geoservice.geoapify.GeoapifyClient;
import com.github.ievhenn.poi.dto.PoiRequest;
import com.github.ievhenn.poi.dto.PoiResponse;
import com.github.ievhenn.poi.mapper.PoiMapper;
import com.github.ievhenn.poi.model.PoiFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PoiService {
    private final GeoapifyClient geoapifyClient;
    private final CategoryUtil categoryUtil;

    public List<PoiResponse> getPoi(PoiRequest request) {

        List<Category> userCategories = categoryUtil.getUserCategoryWithoutChild();
        PoiFilter poiFilter = new PoiFilter(TypePoiRequest.ByBbox, request.getBbox(), userCategories);

        return geoapifyClient.getPois(poiFilter).stream().
                map(PoiMapper::toPoiDtoResponse).
                toList();

    }
}
