package com.github.ievhenn.mapper;

import com.github.ievhenn.dto.category.UserCategoryResponse;
import com.github.ievhenn.dto.category.ExternalUserCategoryResponse;
import com.github.ievhenn.model.UserCategory;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class UserCategoryMapper {

    public static UserCategoryResponse toUserCategoryResponse(UserCategory userCategory) {
        return new UserCategoryResponse(
                userCategory.getId(),
                userCategory.isChecked(),
                userCategory.getName(),
                new ArrayList<>());
    }
    public static List<UserCategoryResponse> toListUserCategoryResponse(List<UserCategory> userCategories) {
        List<UserCategoryResponse> result = new ArrayList<>();

        Map<String, UserCategoryResponse> categoryResponseMap =
                userCategories.stream().
                        collect(Collectors.
                                toMap(UserCategory::getCode,
                                        UserCategoryMapper::toUserCategoryResponse));

        for (UserCategory dto : userCategories) {
            UserCategoryResponse currentElement = categoryResponseMap.get(dto.getCode());
            if (dto.getParent() == null || !categoryResponseMap.containsKey(dto.getParent())) {
                result.add(currentElement);
            } else {
                UserCategoryResponse currentParent = categoryResponseMap.get(dto.getParent());
                currentParent.getChildren().add(currentElement);
            }
        }
        return result;
    }
    public static UserCategory toUserCategory(ExternalUserCategoryResponse inputData){
        return new UserCategory(
                inputData.getId(),
                inputData.getCode(),
                inputData.getName(),
                inputData.getParent(),
                inputData.isChecked()
        );
    }
    public static List<UserCategory> toListUserCategory(List<ExternalUserCategoryResponse> inputList){
        return inputList.stream().map(UserCategoryMapper::toUserCategory).collect(Collectors.toList());
    }

}
