package com.github.ievhenn.extgeoservice.entity;

import com.github.ievhenn.category.entity.BasicCategoryEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "geo_service_categories", schema = "geo")
public class GeoServiceCategoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "geo_services_id")
    private GeoServiceEntity geoService;

    @ManyToOne(optional = false)
    @JoinColumn(name = "basic_categories_id")
    private BasicCategoryEntity basicCategory;

    @Column(name = "name", nullable = false,unique = true,length = 150)
    private String name;
}
