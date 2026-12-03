package com.jforcetask2.Product.order.management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jforcetask2.Product.order.management.entity.Order;


public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUser_IdOrderByOrderDateDesc(Long userId);
}
