package com.github.ievhenn.geoservice.repository;

import com.github.ievhenn.geoservice.entity.GeoServiceEntity;
import com.github.ievhenn.geoservice.entity.GeoServiceCategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GeoServiceCategoryRepository extends JpaRepository<GeoServiceCategoryEntity, Integer> {
    public List<GeoServiceCategoryEntity> findAllByGeoServiceAndBasicCategory_IdIn(GeoServiceEntity geoService, List<Integer> basicCategoryIds);
}
