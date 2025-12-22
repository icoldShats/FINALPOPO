package com.example.demo.restApi.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.restApi.api.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
