package com.github.ievhenn.poi.model;

import com.github.ievhenn.category.model.Category;
import com.github.ievhenn.extgeoservice.common.TypePoiRequest;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class PoiFilter {
    private TypePoiRequest type;
    private Bbox bbox;
    private List<Category> categories;
}
