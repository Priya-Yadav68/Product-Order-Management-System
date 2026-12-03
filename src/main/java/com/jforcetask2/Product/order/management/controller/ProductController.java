package com.jforcetask2.Product.order.management.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jforcetask2.Product.order.management.dto.ProductDTO;
import com.jforcetask2.Product.order.management.entity.Product;
import com.jforcetask2.Product.order.management.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // Add Product
    @PostMapping
    public Product addProduct(@Valid @RequestBody ProductDTO request) {
        return productService.addProduct(request);
    }
    
 // Get all active products
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }
    
 // Get products by category
    @GetMapping("/category/{categoryId}")
    public List<Product> getProductsByCategory(@PathVariable Long categoryId) {
        return productService.getProductsByCategory(categoryId);
    }
    
 // Update product
    @PutMapping("/{id}")
    public Product updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductDTO request) {

        return productService.updateProduct(id, request);
    }
    
 // Enable/Disable product
    @PatchMapping("/{id}/status")
    public Product changeProductStatus(
            @PathVariable Long id,
            @RequestParam boolean active) {

        return productService.changeProductStatus(id, active);
    }
}
