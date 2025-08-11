package com.github.ievhenn.category.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "basic_category_localizations", schema = "geo")
public class BasicCategoryLocalizationEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @ManyToOne
    @JoinColumn(name = "basic_categories_id",nullable = false)
    private BasicCategoryEntity basicCategory;
    @Column(nullable = false,length = 10)
    private String language;
    @Column(nullable = false,length = 50)
    private String name;
    @Column
    private String description;
}
