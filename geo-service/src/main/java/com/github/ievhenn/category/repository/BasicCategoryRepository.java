package com.github.ievhenn.category.repository;

import com.github.ievhenn.category.entity.BasicCategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BasicCategoryRepository extends JpaRepository<BasicCategoryEntity, Integer> {

    public Optional<BasicCategoryEntity> findFirstByCode(String code);


}
