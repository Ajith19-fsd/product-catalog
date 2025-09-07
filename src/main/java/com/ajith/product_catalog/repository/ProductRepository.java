package com.ajith.product_catalog.repository;

import com.ajith.product_catalog.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Fetch products by category
    List<Product> findByCategory(String category);
}