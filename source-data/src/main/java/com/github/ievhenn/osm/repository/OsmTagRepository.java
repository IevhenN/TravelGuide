package com.github.ievhenn.osm.repository;

import com.github.ievhenn.osm.entity.OsmTag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface OsmTagRepository extends JpaRepository<OsmTag, Integer>, OsmTagRepositoryCustom {

}
