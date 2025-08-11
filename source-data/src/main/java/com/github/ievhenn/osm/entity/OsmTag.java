package com.github.ievhenn.osm.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="tags",schema = "osm")
public class OsmTag {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "key_tag", unique = true, length = 150)
    @Size(min = 1)
    private String key;
    @Column(name = "count_all")
    private int countAll;
    @Column(name = "count_all_fraction")
    private float countAllFraction;
    @Column(name = "count_nodes")
    private int countNodes;
    @Column(name = "count_nodes_fraction")
    private float countNodesFraction;
    @Column(name = "count_ways")
    private int countWays;
    @Column(name = "count_ways_fraction")
    private float countWaysFraction;
    @Column(name = "count_relations")
    private int countRelations;
    @Column(name = "count_relations_fraction")
    private float countRelationsFraction;
    @Column(name = "values_all")
    private int valuesAll;
    @Column(name = "users_all")
    private int usersAll;
    @Column(name = "in_wiki")
    private boolean inWiki;
    @Column
    private int projects;
}
