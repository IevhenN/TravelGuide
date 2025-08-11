package com.github.ievhenn.osm.repository;

import com.github.ievhenn.osm.entity.OsmTag;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class OsmTagRepositoryCustomImpl implements OsmTagRepositoryCustom{
    private final JdbcTemplate jdbcTemplate;

    private static final String UPSERT_SQL = """
        INSERT INTO osm.tags (
            key_tag, count_all, count_all_fraction, count_nodes, count_nodes_fraction,
            count_ways, count_ways_fraction, count_relations, count_relations_fraction,
            values_all, users_all, in_wiki, projects
        ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        ON CONFLICT (key_tag) DO UPDATE SET
            count_all = EXCLUDED.count_all,
            count_all_fraction = EXCLUDED.count_all_fraction,
            count_nodes = EXCLUDED.count_nodes,
            count_nodes_fraction = EXCLUDED.count_nodes_fraction,
            count_ways = EXCLUDED.count_ways,
            count_ways_fraction = EXCLUDED.count_ways_fraction,
            count_relations = EXCLUDED.count_relations,
            count_relations_fraction = EXCLUDED.count_relations_fraction,
            values_all = EXCLUDED.values_all,
            users_all = EXCLUDED.users_all,
            in_wiki = EXCLUDED.in_wiki,
            projects = EXCLUDED.projects
    """;

    @Transactional
    public void saveAllOrUpdate(List<OsmTag> tags) {
        int batchSize = 1000;
        for (int i = 0; i < tags.size(); i += batchSize) {
            List<OsmTag> batch = tags.subList(i, Math.min(i + batchSize, tags.size()));
            jdbcTemplate.batchUpdate(UPSERT_SQL, batch, batchSize, (ps, tag) -> {
                ps.setString(1, tag.getKey());
                ps.setInt(2, tag.getCountAll());
                ps.setFloat(3, tag.getCountAllFraction());
                ps.setInt(4, tag.getCountNodes());
                ps.setFloat(5, tag.getCountNodesFraction());
                ps.setInt(6, tag.getCountWays());
                ps.setFloat(7, tag.getCountWaysFraction());
                ps.setInt(8, tag.getCountRelations());
                ps.setFloat(9, tag.getCountRelationsFraction());
                ps.setInt(10, tag.getValuesAll());
                ps.setFloat(11, tag.getUsersAll());
                ps.setBoolean(12, tag.isInWiki());
                ps.setInt(13, tag.getProjects());
            });
        }
    }
}
