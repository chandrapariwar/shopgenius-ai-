package com.shopgenius.product.repository;

import com.shopgenius.product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // JpaRepository hume findAll(), findById(), save(), delete() jaise methods free mein deta hai.
}