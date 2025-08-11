package com.github.ievhenn.category.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Category {
    private Integer id;
    private String code;
    private String parent;
}
