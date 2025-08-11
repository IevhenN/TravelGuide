package com.github.ievhenn.dto.category;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class UserCategoryResponse {
    private Integer id;
    private boolean checked;
    private String name;
    private List<UserCategoryResponse> children;
}