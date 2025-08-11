package com.github.ievhenn.osm.service;

import com.github.ievhenn.osm.client.OsmRest;
import com.github.ievhenn.osm.entity.OsmTag;
import com.github.ievhenn.osm.mapper.OsmTagMapper;
import com.github.ievhenn.osm.model.OsmTagResponse;
import com.github.ievhenn.osm.repository.OsmTagRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OsmLoaderDefault implements OsmLoader {
    private final OsmRest osmRest;
    private final OsmTagMapper osmTagMapper;
    private final OsmTagRepository osmTagRepository;

    @Override
    public void loadAllKeyTags() {
        OsmTagResponse allKeyTags = this.osmRest.getAllKeyTags();
        List<OsmTag> osmTagList = allKeyTags.getData().stream()
                .filter(entry -> entry.getKey() != null && !entry.getKey().trim().isEmpty())
                .map(osmTagMapper::toEntity)
                .toList();


        osmTagRepository.saveAllOrUpdate(osmTagList);
    }
}
