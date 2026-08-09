package com.ecommerce.product.service;

import com.ecommerce.product.model.Category;

import java.util.List;

public interface ICategoryService {
    Category createCategory(Category category);
    List<Category> getCategories();
    void deleteCategory(Long id);
}
