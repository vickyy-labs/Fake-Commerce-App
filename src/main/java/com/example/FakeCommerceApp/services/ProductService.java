package com.example.FakeCommerceApp.services;

import com.example.FakeCommerceApp.dtos.CreateProductRequestDto;
import com.example.FakeCommerceApp.repository.ProductRepository;
import com.example.FakeCommerceApp.schema.Product;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductService {

   private final ProductRepository productRepository;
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
        Product newProduct = Product.builder()
                .title(requestDto.getTitle())
                .price(requestDto.getPrice())
                .description(requestDto.getDescription())
                .rating(requestDto.getRating())
//                .category(requestDto.getCategory())
                .build();

        return productRepository.save(newProduct);
  }

   public void deleteProduct(Long id){
        productRepository.deleteById(id);
   }
}
