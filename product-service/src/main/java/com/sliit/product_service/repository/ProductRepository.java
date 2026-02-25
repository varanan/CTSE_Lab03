package com.sliit.product_service.repository;

import com.sliit.product_service.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // No code needed here now.
    // JpaRepository already gives: save(), findAll(), findById(), deleteById(), existsById()...
}
