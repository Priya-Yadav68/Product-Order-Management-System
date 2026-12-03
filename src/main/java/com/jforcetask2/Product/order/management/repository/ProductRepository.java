package com.jforcetask2.Product.order.management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jforcetask2.Product.order.management.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByActiveTrue();

    List<Product> findByCategoryIdAndActiveTrue(Long categoryId);

}
