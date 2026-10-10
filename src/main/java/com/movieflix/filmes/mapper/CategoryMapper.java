package com.movieflix.filmes.mapper;

import com.movieflix.filmes.controller.request.CategoryRequest;
import com.movieflix.filmes.controller.response.CategoryResponse;
import com.movieflix.filmes.entity.Category;
import lombok.experimental.UtilityClass;

@UtilityClass
public class CategoryMapper {

    public static Category toCategory(CategoryRequest categoryRequest) {
        return Category
                .builder()
                .name(categoryRequest.name())
                .build();
    }

    public static CategoryResponse toCategoryResponse(Category category) {
        return CategoryResponse
                .builder()
                .id(category.getId())
                .name(category.getName())
                .build();
    }

}
