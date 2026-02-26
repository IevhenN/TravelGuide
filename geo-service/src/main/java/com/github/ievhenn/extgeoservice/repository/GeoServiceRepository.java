package com.github.ievhenn.extgeoservice.repository;

import com.github.ievhenn.extgeoservice.entity.GeoServiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GeoServiceRepository extends JpaRepository<GeoServiceEntity, Integer> {
    public Optional<GeoServiceEntity> findByName(String name);
}
