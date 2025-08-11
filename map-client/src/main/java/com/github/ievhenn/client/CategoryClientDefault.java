package com.github.ievhenn.client;

import com.github.ievhenn.dto.category.ChangeCategoryRequest;
import com.github.ievhenn.dto.category.ExternalUserCategoryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.client.RestClient;

import java.util.List;

@RequiredArgsConstructor
public class CategoryClientDefault implements CategoryClient{
    private static final ParameterizedTypeReference<List<ExternalUserCategoryResponse>> POINTRESPONSE_LIST_TYPE
            = new ParameterizedTypeReference<>() {};

    private final RestClient restClient;

     @Override
    public List<ExternalUserCategoryResponse> getCheckedCategories() {

        return restClient.get().uri(uriBuilder -> uriBuilder.path("/categories").build())
//                .body(nodeRequest)
                .retrieve()
                .body(POINTRESPONSE_LIST_TYPE);

    }

    @Override
    public void changeCheckedCategory(ChangeCategoryRequest checkedCategory) {

       restClient.post().uri(uriBuilder -> uriBuilder.path("/categories/selection").build())
                .body(checkedCategory)
                .retrieve()
                .toBodilessEntity();
    }
}
