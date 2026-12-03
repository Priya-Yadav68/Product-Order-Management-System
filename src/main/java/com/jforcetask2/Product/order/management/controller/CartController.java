package com.jforcetask2.Product.order.management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jforcetask2.Product.order.management.entity.Cart;
import com.jforcetask2.Product.order.management.entity.CartItem;
import com.jforcetask2.Product.order.management.service.CartService;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    // Add product to cart
    @PostMapping("/add")
    public CartItem addToCart(
            @RequestParam Long userId,
            @RequestParam Long productId,
            @RequestParam Integer quantity) {

        return cartService.addToCart(userId, productId, quantity);
    }
    
 // View cart
    @GetMapping("/{userId}")
    public Cart getCart(@PathVariable Long userId) {
        return cartService.getCart(userId);
    }
    
 // Update cart item quantity
    @PutMapping("/update")
    public CartItem updateCartItem(
            @RequestParam Long userId,
            @RequestParam Long productId,
            @RequestParam Integer quantity) {

        return cartService.updateCartItem(userId, productId, quantity);
    }
    
 // Remove product from cart
    @DeleteMapping("/remove")
    public String removeCartItem(
            @RequestParam Long userId,
            @RequestParam Long productId) {

        return cartService.removeCartItem(userId, productId);
    }
}