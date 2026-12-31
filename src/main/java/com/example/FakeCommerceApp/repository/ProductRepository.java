package com.example.FakeCommerceApp.repository;

import com.example.FakeCommerceApp.schema.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository      // it will automatically create object and implements this class methods
public interface ProductRepository extends JpaRepository <Product ,Long> {

}
