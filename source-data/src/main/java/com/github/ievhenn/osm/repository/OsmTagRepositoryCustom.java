package com.github.ievhenn.osm.repository;

import com.github.ievhenn.osm.entity.OsmTag;

import java.util.List;

public interface OsmTagRepositoryCustom {
    public void saveAllOrUpdate(List<OsmTag> tags);
}
