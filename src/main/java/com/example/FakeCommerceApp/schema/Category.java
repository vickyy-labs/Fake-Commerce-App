package com.example.FakeCommerceApp.schema;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Data
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "categories")   //hibernate automatically create table
public class Category extends BaseEntity{
    String name;
}
