package com.github.ievhenn.category.entity;

import com.github.ievhenn.extgeoservice.entity.GeoServiceCategoryEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "basic_categories", schema = "geo")
public class BasicCategoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "code", nullable = false, unique = true, length = 150)
    private String code;

    @Column(name = "parent", length = 150)
    private String parent;

    @OneToMany(mappedBy = "basicCategory",cascade = CascadeType.ALL)
    List<BasicCategoryLocalizationEntity> names = new ArrayList<>();

    @OneToMany(mappedBy = "basicCategory",cascade = CascadeType.ALL)
    private List<GeoServiceCategoryEntity> geoServiceCategories;

    @ManyToMany
    @JoinTable(
            name = "categories_mapping",
            schema = "geo",
            joinColumns = @JoinColumn(name = "basic_categories_id"),
            inverseJoinColumns = @JoinColumn(name = "geo_service_categories_id"))
    private List<GeoServiceCategoryEntity> servicesCategory = new ArrayList<>();
}
