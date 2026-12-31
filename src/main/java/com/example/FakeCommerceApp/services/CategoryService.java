package com.example.FakeCommerceApp.services;

import com.example.FakeCommerceApp.dtos.CreateCategoryRequestDto;
import com.example.FakeCommerceApp.repository.CategoryRepository;
import com.example.FakeCommerceApp.schema.Category;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CategoryService {
 private final CategoryRepository categoryRepository;

 public Category createCategory(CreateCategoryRequestDto categoryRequestDto){
      Category newCategory = Category.builder()
              .name(categoryRequestDto.getName())
              .build();

      return categoryRepository.save(newCategory);
 }
  public List<Category> getAllCategories(){
     return categoryRepository.findAll();
  }
  public Category getCategoryById(Long id){
     return categoryRepository.findById(id)
             .orElseThrow(()-> new RuntimeException("category not found"));
  }
  public void deleteCategory(Long id){
      categoryRepository.deleteById(id);
  }
}
