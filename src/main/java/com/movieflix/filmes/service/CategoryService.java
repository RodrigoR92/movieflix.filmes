package com.movieflix.filmes.service;

import com.movieflix.filmes.entity.Category;
import com.movieflix.filmes.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    public Category saveCategory(Category category) {
        return categoryRepository.save(category);
    }

    public Optional<Category> listCategoryId(Long id) {
        return categoryRepository.findById(id);
    }

    public void deleteCategoryId(Long id) {
        categoryRepository.deleteById(id);
    }
}
