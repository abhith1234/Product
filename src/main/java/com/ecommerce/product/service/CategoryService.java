package com.ecommerce.product.service;

import com.ecommerce.product.model.Category;
import com.ecommerce.product.repo.CategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService implements ICategoryService {

    @Autowired
    private CategoryRepo categoryRepo;

    @Override
    public Category createCategory(Category category) {
        if (category.getId() == null) {
            return categoryRepo.save(category);
        }
        Category existingCategory = categoryRepo.findById(category.getId()).orElse(null);
        if (existingCategory != null) {
            existingCategory.setTitle(category.getTitle());
            existingCategory.setDescription(category.getDescription());
            return categoryRepo.save(existingCategory);
        } else {
            throw new IllegalStateException("Category with id " + category.getId() + " does not exist.");
        }
    }

    @Override
    public List<Category> getCategories() {
        return categoryRepo.findAll();
    }

    @Override
    public void deleteCategory(Long id) {
        categoryRepo.deleteById(id);
    }
}
