package com.jforcetask2.Product.order.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jforcetask2.Product.order.management.entity.OrderItem;


public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

}
