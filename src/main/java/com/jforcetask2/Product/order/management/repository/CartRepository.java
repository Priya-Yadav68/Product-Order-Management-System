package com.jforcetask2.Product.order.management.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jforcetask2.Product.order.management.entity.Cart;

public interface CartRepository extends JpaRepository<Cart, Long> {

    Optional<Cart> findByUser_Id(Long userId);
}
