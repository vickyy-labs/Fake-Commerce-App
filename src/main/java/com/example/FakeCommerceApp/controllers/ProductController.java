package com.example.FakeCommerceApp.controllers;

import com.example.FakeCommerceApp.dtos.CreateProductRequestDto;
import com.example.FakeCommerceApp.schema.Product;
import com.example.FakeCommerceApp.services.ProductService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
//@RequiredArgsConstructor
@AllArgsConstructor
public class ProductController {
  private final ProductService productService;

//    public ProductController(ProductService productService) {
//        this.productService = productService;
//    }

    @GetMapping
    public List<Product> getALlProducts(){
        return productService.getAllProducts();
    }

    @PostMapping
    public Product createProduct(CreateProductRequestDto requestDto){
      return productService.CreateProduct(requestDto);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
    }

}
