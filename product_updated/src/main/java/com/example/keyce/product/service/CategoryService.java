package com.example.keyce.product.service;

import com.example.keyce.product.model.Category;
import java.util.List;
import java.util.Optional;

public interface CategoryService {
    Category create(Category category);
    List<Category> getAllCategories();
    Optional<Category> getCategoryById(Long id);
    void delete(Long id);
}
