package com.example.FakeCommerceApp.schema;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Data
@MappedSuperclass
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "Orders")
public class Orders extends BaseEntity {
   private OrderStatus status;

   @ManyToMany  //stablaized relationship between two tables
   @JoinTable(                // it will create tables without creating other schema for orderProducts
           name = "orderProducts",
           joinColumns = @JoinColumn(name = "orderId"), // the foreign key belonging to same schema -- order
           inverseJoinColumns = @JoinColumn(name = "productId") // the fk belonging to other schema -- products

   )
   public List<Product> products;
}
