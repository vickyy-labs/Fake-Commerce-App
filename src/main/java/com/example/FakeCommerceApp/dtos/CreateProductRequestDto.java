package com.example.FakeCommerceApp.dtos;

import lombok.*;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateProductRequestDto {
   private String title;
    private String description;
//    private String image;
    private BigDecimal price;
    private String rating;
    private Long categoryId;
}
