package com.jforcetask2.Product.order.management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.jforcetask2.Product.order.management.entity.Order;
import com.jforcetask2.Product.order.management.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/checkout")
    public Order placeOrder(
            @RequestParam Long userId,
            @RequestParam Long addressId) {

        return orderService.placeOrder(userId, addressId);
    }
    
    @GetMapping("/history/{userId}")
    public List<Order> getOrderHistory(@PathVariable Long userId) {

        return orderService.getOrderHistory(userId);
    }
}