package com.github.ievhenn.dto.category;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ExternalUserCategoryResponse {
    private Integer id;
    private String code;
    private String name;
    private String parent;
    private boolean checked;
}
