package org.example.productservice.controllers;

import org.example.productservice.models.Category;
import org.example.productservice.repositories.CategoryRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/categories")
public class CategoryController {
//    write category service later
//    private CategoryService categoryService;
    private CategoryRepository categoryRepository;

    public CategoryController(CategoryRepository categoryRepository) {
//        this.categoryService = categoryService;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping("/{id}")
    public Category getCategoryById(@PathVariable("id") Long id) {
        Category category = categoryRepository.findById(id).orElse(null);
        return category;
    }
}
