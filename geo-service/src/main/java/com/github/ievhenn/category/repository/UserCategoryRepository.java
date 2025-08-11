package com.github.ievhenn.category.repository;

import com.github.ievhenn.category.model.UserCategory;
import com.github.ievhenn.category.entity.UserCategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface UserCategoryRepository extends JpaRepository<UserCategoryEntity, Integer> {

    public void deleteByBasicCategory_IdIn(Set<Integer> basicCategoryIds);
    public List<UserCategoryEntity> findAllByBasicCategory_IdIn(Set<Integer> basicCategoryIds);

    @Query(value =
            "SELECT new com.github.ievhenn.category.model.UserCategory(" +
                    "   bc.id," +
                    "   bc.code," +
                    "   bcl.name," +
                    "   bc.parent," +
                    "   CASE " +
                    "       WHEN uc.id IS NULL THEN FALSE ELSE TRUE END " +
                    ") checked" +
                    "   FROM" +
                    "       BasicCategoryEntity bc" +
                    "   LEFT JOIN UserCategoryEntity uc ON bc.id = uc.basicCategory.id " +
                    "LEFT JOIN BasicCategoryLocalizationEntity bcl ON bc.id = bcl.basicCategory.id AND bcl.language = 'uk'" +
                    "WHERE " +
                    "   (:codeFilter IS NULL OR bc.code = :codeFilter OR bc.code LIKE CONCAT(:codeFilter, '.%')) " +
                    "AND " +
                    "   (:parentFilter IS NULL OR bc.parent = :parentFilter) " +
                    "AND " +
                    "   (:checkedFilter IS NULL OR " +
                    "       CASE WHEN uc.id IS NULL THEN FALSE ELSE TRUE END = :checkedFilter" +
                    "   ) " +
                    "ORDER BY bc.code")
    public List<UserCategory> getUserCategory(
            @Param("codeFilter") String codeFilter,
            @Param("parentFilter") String parentFilter,
            @Param("checkedFilter") Boolean checkedFilter
    );
}
