package com.github.ievhenn.category.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserCategory {
    private Integer id; // id basic category
    private String code;
    private String name;
    private String parent;
    private boolean checked;
}
