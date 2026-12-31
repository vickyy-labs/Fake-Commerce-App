package com.example.FakeCommerceApp.controllers;


import com.example.FakeCommerceApp.dtos.CreateCategoryRequestDto;
import com.example.FakeCommerceApp.schema.Category;
import com.example.FakeCommerceApp.services.CategoryService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Service
@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/categories")
public class CategoryController {
    private final CategoryService categoryService;

    @PostMapping  // creating category through api
    public Category createCategory(@RequestBody CreateCategoryRequestDto categoryRequestDto){
        return categoryService.createCategory(categoryRequestDto);
    }
    @GetMapping // getting all categor
    public List<Category> getAllCategories(){
       return categoryService.getAllCategories();
    }
    @GetMapping("/{id}")
    public Category getCategoryById(@PathVariable Long id){
        return categoryService.getCategoryById(id);
    }
    @DeleteMapping("/{id}")
    public void deleteCategory(@PathVariable Long id){
        categoryService.deleteCategory(id);
    }
}
