package com.jforcetask2.Product.order.management.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jforcetask2.Product.order.management.entity.Inventory;


public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    Optional<Inventory> findByProductId(Long productId);

}
