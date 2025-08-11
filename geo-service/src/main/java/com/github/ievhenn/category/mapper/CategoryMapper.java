package com.github.ievhenn.category.mapper;

import com.github.ievhenn.category.entity.BasicCategoryEntity;
import com.github.ievhenn.category.model.Category;
import com.github.ievhenn.category.model.UserCategory;

import java.util.List;
import java.util.stream.Collectors;

public class CategoryMapper {

    public static List<Category> fromUserCategoryDto(List<UserCategory> userCategories) {
        return userCategories.stream().map(CategoryMapper::fromUserCategoryDto).collect(Collectors.toList());
    }

    public static Category fromUserCategoryDto(UserCategory userCategory) {
        return new Category(
                userCategory.getId(),
                userCategory.getCode(),
                userCategory.getParent()
        );
    }
    public static Category fromBasicCategoryEntity(BasicCategoryEntity basicCategoryEntity) {
        return new Category(
                basicCategoryEntity.getId(),
                basicCategoryEntity.getCode(),
                basicCategoryEntity.getParent()
        );
    }

}
