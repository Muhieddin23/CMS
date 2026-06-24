package com.cms.repository;

import com.cms.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // Search products by name (case-insensitive)
    List<Product> findByNameContainingIgnoreCase(String name);

    // Search products under a maximum price
    List<Product> findByPriceLessThanEqual(Double price);

    // Search products released after a certain date
    List<Product> findByReleaseDateAfter(java.time.LocalDate date);
}

