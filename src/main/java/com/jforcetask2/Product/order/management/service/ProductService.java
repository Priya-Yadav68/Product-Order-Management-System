package com.jforcetask2.Product.order.management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jforcetask2.Product.order.management.dto.ProductDTO;
import com.jforcetask2.Product.order.management.entity.Category;
import com.jforcetask2.Product.order.management.entity.Product;
import com.jforcetask2.Product.order.management.exception.ResourceNotFoundException;
import com.jforcetask2.Product.order.management.entity.Inventory;
import com.jforcetask2.Product.order.management.repository.CategoryRepository;
import com.jforcetask2.Product.order.management.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    // Add product
    public Product addProduct(ProductDTO request) {

        Optional<Category> categoryOptional =
                categoryRepository.findById(request.getCategoryId());

        if (!categoryOptional.isPresent()) {
        	throw new ResourceNotFoundException("Category not found");
        }

        Category category = categoryOptional.get();

        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setCategory(category);

        // Create inventory
        Inventory inventory = new Inventory();
        inventory.setQuantity(request.getQuantity());
        inventory.setProduct(product);
        product.setInventory(inventory);

        return productRepository.save(product);
    }

    // Get all active products
    public List<Product> getAllProducts() {
        return productRepository.findByActiveTrue();
    }
    
 // Get products by category
    public List<Product> getProductsByCategory(Long categoryId) {
        return productRepository.findByCategoryIdAndActiveTrue(categoryId);
    }
    
 // Update product
    public Product updateProduct(Long id, ProductDTO request) {

        Optional<Product> productOptional = productRepository.findById(id);

        if (!productOptional.isPresent()) {
        	throw new ResourceNotFoundException("Product not found");
        }

        Optional<Category> categoryOptional =
                categoryRepository.findById(request.getCategoryId());

        if (!categoryOptional.isPresent()) {
        	throw new ResourceNotFoundException("Category not found");
        }

        Product product = productOptional.get();

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setCategory(categoryOptional.get());

        product.getInventory().setQuantity(request.getQuantity());

        return productRepository.save(product);
    }
    
 // Enable/Disable product
    public Product changeProductStatus(Long id, boolean active) {

        Optional<Product> productOptional = productRepository.findById(id);

        if (!productOptional.isPresent()) {
        	throw new ResourceNotFoundException("Product not found");
        }

        Product product = productOptional.get();
        product.setActive(active);

        return productRepository.save(product);
    }
}