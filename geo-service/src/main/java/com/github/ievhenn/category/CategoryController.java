package com.github.ievhenn.category;

import com.github.ievhenn.category.dto.UserCategoryChangeRequest;
import com.github.ievhenn.category.dto.UserCategoryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api")
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping("categories")
    public List<UserCategoryResponse> getUserCategories() {
        return categoryService.getUserCategories();
    }

    @PostMapping("categories/selection")
    public void changeCategorySelection(@RequestBody UserCategoryChangeRequest request) {
        categoryService.changeCategorySelection(request);
    }


}
