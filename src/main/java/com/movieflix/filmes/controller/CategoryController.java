package com.movieflix.filmes.controller;

import com.movieflix.filmes.controller.request.CategoryRequest;
import com.movieflix.filmes.controller.response.CategoryResponse;
import com.movieflix.filmes.entity.Category;
import com.movieflix.filmes.mapper.CategoryMapper;
import com.movieflix.filmes.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movieflix/category")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping
    public ResponseEntity<List<CategoryResponse>> findAll() {
        List<CategoryResponse> categories = categoryService.findAll()
                .stream()
                .map(CategoryMapper::toCategoryResponse)
                .toList();

        return ResponseEntity.ok(categories);
    }

    @PostMapping
    public ResponseEntity<CategoryResponse> savedCategory(@Valid @RequestBody CategoryRequest request) {
        Category savedCategory = categoryService.saveCategory(CategoryMapper.toCategory(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(CategoryMapper.toCategoryResponse(savedCategory));
    }

    @GetMapping("{id}")
    public ResponseEntity<CategoryResponse> listCategoryId(@PathVariable Long id) {
        return categoryService.listCategoryId(id)
                .map(category -> ResponseEntity.ok(CategoryMapper.toCategoryResponse(category)))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteCategoryId(@PathVariable Long id) {
        categoryService.deleteCategoryId(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
