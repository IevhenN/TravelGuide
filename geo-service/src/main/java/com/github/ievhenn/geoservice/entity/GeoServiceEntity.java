package com.github.ievhenn.geoservice.entity;

import com.github.ievhenn.geoservice.entity.GeoServiceCategoryEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "geo_services", schema = "geo")
public class GeoServiceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "name", nullable = false, unique = true, length = 30)
    private String name;
    @OneToMany(mappedBy = "geoService",cascade = CascadeType.ALL)
    private List<GeoServiceCategoryEntity> geoServiceCategories;
}
