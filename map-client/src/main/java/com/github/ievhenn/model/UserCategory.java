package com.github.ievhenn.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserCategory {
    private Integer id;
    private String code;
    private String name;
    private String parent;
    private boolean checked;
}
