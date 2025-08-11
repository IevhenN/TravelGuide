package com.github.ievhenn.category.utils;

import com.github.ievhenn.category.model.Category;
import com.github.ievhenn.category.mapper.CategoryMapper;
import com.github.ievhenn.category.repository.UserCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Component
@RequiredArgsConstructor
public class CategoryUtil {
    private final UserCategoryRepository userCategoryRepository;
    public List<Category> getUserCategoryWithoutChild() {
        List<Category> categories = CategoryMapper.fromUserCategoryDto(
                userCategoryRepository.getUserCategory(
                        null,
                        null,
                        true));

        return clearSubordinateCategories(categories);
    }

    private List<Category> clearSubordinateCategories(List<Category> categories) {
        List<Category> result = new ArrayList<>();

        categories.sort(Comparator.comparingInt(e -> e.getCode().length()));

        for (Category category : categories) {
            boolean isChild = false;

            for (Category parent : result) {
                if (category.getCode().startsWith(parent.getCode() + ".")) {
                    isChild = true;
                    break;
                }
            }

            if (!isChild) {
                result.add(category);
            }
        }

        return result;
    }
}
