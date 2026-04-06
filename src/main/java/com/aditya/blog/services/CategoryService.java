package com.aditya.blog.services;

import com.aditya.blog.domain.dtos.CreateCategoryRequest;
import com.aditya.blog.domain.entities.Category;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.UUID;

public interface CategoryService {
    List<Category> listCategories();
    Category createCategory(Category category);
    void deleteCategory(UUID id);
    Category getCategoryById(UUID id);
}
