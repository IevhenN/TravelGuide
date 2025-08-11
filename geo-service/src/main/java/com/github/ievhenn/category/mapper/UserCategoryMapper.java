package com.github.ievhenn.category.mapper;

import com.github.ievhenn.category.dto.UserCategoryResponse;
import com.github.ievhenn.category.model.UserCategory;

import java.util.List;
import java.util.stream.Collectors;

public class UserCategoryMapper {

    public static UserCategoryResponse toUserCategoryResponse(UserCategory userCategory){
        return new UserCategoryResponse(
                userCategory.getId(),
                userCategory.getCode(),
                userCategory.getName(),
                userCategory.getParent(),
                userCategory.isChecked()
        );
    }

    public static List<UserCategoryResponse> toUserCategoryResponse(List<UserCategory> userCategories){
        return userCategories.stream().
                map(UserCategoryMapper::toUserCategoryResponse).
                collect(Collectors.toList());
    }

}
