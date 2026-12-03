package com.jforcetask2.Product.order.management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.jforcetask2.Product.order.management.dto.CategoryDTO;
import com.jforcetask2.Product.order.management.entity.Category;
import com.jforcetask2.Product.order.management.service.CategoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping
    public Category addCategory(@Valid @RequestBody CategoryDTO request) {
        return categoryService.addCategory(request);
    }

    @GetMapping
    public List<Category> getAllCategories() {
        return categoryService.getAllCategories();
    }
}