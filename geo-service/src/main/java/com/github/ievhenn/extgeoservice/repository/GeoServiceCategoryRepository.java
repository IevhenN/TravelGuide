package com.github.ievhenn.extgeoservice.repository;

import com.github.ievhenn.extgeoservice.entity.GeoServiceEntity;
import com.github.ievhenn.extgeoservice.entity.GeoServiceCategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GeoServiceCategoryRepository extends JpaRepository<GeoServiceCategoryEntity, Integer> {
    public List<GeoServiceCategoryEntity> findAllByGeoServiceAndBasicCategory_IdIn(GeoServiceEntity geoService, List<Integer> basicCategoryIds);
}
