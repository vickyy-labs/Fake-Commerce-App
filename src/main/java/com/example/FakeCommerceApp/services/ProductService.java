package com.example.FakeCommerceApp.services;

import com.example.FakeCommerceApp.dtos.CreateProductRequestDto;
import com.example.FakeCommerceApp.repository.CategoryRepository;
import com.example.FakeCommerceApp.repository.ProductRepository;
import com.example.FakeCommerceApp.schema.Category;
import com.example.FakeCommerceApp.schema.Product;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductService {

   private final ProductRepository productRepository;
   private final CategoryRepository categoryRepository;
//
//    public ProductService(ProductRepository productRepository) {
//        this.productRepository = productRepository;


    public List<Product> getAllProducts(){
      return productRepository.findAll();
  }

  public Product getProductById(Long id){
        return productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("product not found"));
  }

  public Product CreateProduct(CreateProductRequestDto requestDto){
      Long categoryId = requestDto.getCategoryId();
      if (categoryId == null) {
          throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "categoryId is required");
      }

      Category category = categoryRepository.findById(requestDto.getCategoryId())
              .orElseThrow(()-> new RuntimeException("category not found: " + categoryId));

        Product newProduct = Product.builder()
                .title(requestDto.getTitle())
                .price(requestDto.getPrice())
                .description(requestDto.getDescription())
                .rating(requestDto.getRating())
                .category(category)
                .build();

        return productRepository.save(newProduct);
  }

   public void deleteProduct(Long id){
        productRepository.deleteById(id);
   }
}
