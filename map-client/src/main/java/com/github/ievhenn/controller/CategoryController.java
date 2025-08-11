package com.github.ievhenn.controller;

import com.github.ievhenn.dto.category.UserCategoryResponse;
import com.github.ievhenn.dto.category.ChangeCategoryRequest;
import com.github.ievhenn.mapper.UserCategoryMapper;
import com.github.ievhenn.model.UserCategory;
import com.github.ievhenn.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("map")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService service;
    @GetMapping("categories")
    public List<UserCategoryResponse> getUserCategoriesTree(){
        List<UserCategory> userCategoriesTree = service.getUserCategoryList();

        return UserCategoryMapper.toListUserCategoryResponse(userCategoriesTree);
    }

    @PostMapping("categories/selection")
    public void changeCheckboxCategory(@RequestBody ChangeCategoryRequest request){
        service.changeCheckboxCategory(request);
    }
}
