package com.github.ievhenn.dto.category;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ChangeCategoryRequest {
    private int id;
    private boolean checked;
}
