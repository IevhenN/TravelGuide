package com.github.ievhenn.osm.mapper;

import com.github.ievhenn.osm.entity.OsmTag;
import com.github.ievhenn.osm.model.OsmTagEntry;
import org.springframework.stereotype.Component;

@Component
public class OsmTagMapper {

    public OsmTag toEntity(OsmTagEntry entry){
        OsmTag entity = new OsmTag();
        entity.setKey(entry.getKey());
        entity.setCountAll(entry.getCount_all());
        entity.setCountAllFraction(entry.getCount_all_fraction());
        entity.setCountNodes(entry.getCount_nodes());
        entity.setCountNodesFraction(entry.getCount_nodes_fraction());
        entity.setCountWays(entry.getCount_ways());
        entity.setCountWaysFraction(entry.getCount_ways_fraction());
        entity.setCountRelations(entry.getCount_relations());
        entity.setCountRelationsFraction(entry.getCount_relations_fraction());
        entity.setValuesAll(entry.getValues_all());
        entity.setUsersAll(entry.getUsers_all());
        entity.setInWiki(entry.isIn_wiki());
        entity.setProjects(entry.getProjects());
        return entity;
    }
}
