package com.github.ievhenn.geoservice.repository;

import com.github.ievhenn.geoservice.entity.GeoServiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GeoServiceRepository extends JpaRepository<GeoServiceEntity, Integer> {
    public Optional<GeoServiceEntity> findByName(String name);
}
