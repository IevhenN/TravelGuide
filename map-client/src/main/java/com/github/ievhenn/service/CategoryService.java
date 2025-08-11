package com.github.ievhenn.service;

import com.github.ievhenn.client.CategoryClient;
import com.github.ievhenn.dto.category.ChangeCategoryRequest;
import com.github.ievhenn.mapper.UserCategoryMapper;
import com.github.ievhenn.model.UserCategory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryClient client;
    public List<UserCategory> getUserCategoryList(){
        List<UserCategory> userCategories = UserCategoryMapper.toListUserCategory(client.getCheckedCategories());

        return userCategories;
    }

    public void changeCheckboxCategory(ChangeCategoryRequest request){
        client.changeCheckedCategory(request);
    }
}
