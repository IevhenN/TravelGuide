package com.github.ievhenn.client;

import com.github.ievhenn.dto.category.ChangeCategoryRequest;
import com.github.ievhenn.dto.category.ExternalUserCategoryResponse;

import java.util.List;

public interface CategoryClient {
    public List<ExternalUserCategoryResponse> getCheckedCategories();
    public void changeCheckedCategory(ChangeCategoryRequest checkedCategory);
}
