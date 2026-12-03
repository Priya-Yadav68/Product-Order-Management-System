package com.jforcetask2.Product.order.management.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jforcetask2.Product.order.management.entity.Cart;
import com.jforcetask2.Product.order.management.entity.CartItem;
import com.jforcetask2.Product.order.management.entity.Product;
import com.jforcetask2.Product.order.management.entity.User;
import com.jforcetask2.Product.order.management.exception.ResourceNotFoundException;
import com.jforcetask2.Product.order.management.repository.CartRepository;
import com.jforcetask2.Product.order.management.repository.CartItemRepository;
import com.jforcetask2.Product.order.management.repository.ProductRepository;
import com.jforcetask2.Product.order.management.repository.UserRepository;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    // Add product to cart
    public CartItem addToCart(Long userId, Long productId, Integer quantity) {

        // Find user
        Optional<User> userOptional = userRepository.findById(userId);

        if (!userOptional.isPresent()) {
        	throw new ResourceNotFoundException("Product not found");
        }

        // Find product
        Optional<Product> productOptional = productRepository.findById(productId);

        if (!productOptional.isPresent()) {
            throw new RuntimeException("Product not found");
        }

        Product product = productOptional.get();

        // Check product status
        if (!product.isActive()) {
            throw new RuntimeException("Product is not available");
        }

        // Find user's cart
        Optional<Cart> cartOptional = cartRepository.findByUser_Id(userId);

        Cart cart;

        if (cartOptional.isPresent()) {
            cart = cartOptional.get();
        } else {
            cart = new Cart();
            cart.setUser(userOptional.get());
            cart = cartRepository.save(cart);
        }

        // Create cart item
        CartItem cartItem = new CartItem();
        cartItem.setCart(cart);
        cartItem.setProduct(product);
        cartItem.setQuantity(quantity);

        return cartItemRepository.save(cartItem);
    }
    
 // View user's cart
    public Cart getCart(Long userId) {

        Optional<Cart> cartOptional = cartRepository.findByUser_Id(userId);

        if (!cartOptional.isPresent()) {
        	throw new ResourceNotFoundException("Cart not found");
        }

        return cartOptional.get();
    }
    
 // Update cart item quantity
    public CartItem updateCartItem(Long userId, Long productId, Integer quantity) {

        if (quantity <= 0) {
            throw new RuntimeException("Quantity must be greater than zero");
        }

        Optional<Cart> cartOptional = cartRepository.findByUser_Id(userId);

        if (!cartOptional.isPresent()) {
        	throw new ResourceNotFoundException("Product not found in cart");
        }

        Cart cart = cartOptional.get();

        Optional<CartItem> itemOptional =
                cartItemRepository.findByCart_IdAndProduct_Id(cart.getId(), productId);

        if (!itemOptional.isPresent()) {
            throw new RuntimeException("Product not found in cart");
        }

        CartItem cartItem = itemOptional.get();
        cartItem.setQuantity(quantity);

        return cartItemRepository.save(cartItem);
    }
    
 // Remove product from cart
    public String removeCartItem(Long userId, Long productId) {

        Optional<Cart> cartOptional = cartRepository.findByUser_Id(userId);

        if (!cartOptional.isPresent()) {
        	throw new ResourceNotFoundException("Cart not found");
        }

        Cart cart = cartOptional.get();

        Optional<CartItem> itemOptional =
                cartItemRepository.findByCart_IdAndProduct_Id(cart.getId(), productId);

        if (!itemOptional.isPresent()) {
        	throw new ResourceNotFoundException("Product not found in cart");
        }

        cartItemRepository.delete(itemOptional.get());

        return "Product removed from cart successfully";
    }
}