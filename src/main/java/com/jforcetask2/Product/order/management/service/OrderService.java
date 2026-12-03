package com.jforcetask2.Product.order.management.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jforcetask2.Product.order.management.entity.*;
import com.jforcetask2.Product.order.management.exception.ResourceNotFoundException;
import com.jforcetask2.Product.order.management.repository.*;

@Service
public class OrderService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private InventoryRepository inventoryRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Transactional
    public Order placeOrder(Long userId, Long addressId) {

        // Get user
        Optional<User> user = userRepository.findById(userId);

        if (!user.isPresent()) {
            throw new RuntimeException("User not found");
        }

        // Get cart
        Optional<Cart> cartData = cartRepository.findByUser_Id(userId);

        if (!cartData.isPresent()) {
            throw new RuntimeException("Cart not found");
        }

        Cart cart = cartData.get();
        List<CartItem> items = cart.getItems();

        if (items.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        // Check address
        Optional<Address> address =
                addressRepository.findByIdAndUser_Id(addressId, userId);

        if (!address.isPresent()) {
            throw new RuntimeException("Address not found");
        }

        // Check stock availability
        for (CartItem item : items) {

            Optional<Inventory> inventory =
                    inventoryRepository.findByProductId(item.getProduct().getId());

            if (!inventory.isPresent() ||
                inventory.get().getQuantity() < item.getQuantity()) {

                throw new RuntimeException("Insufficient stock");
            }
        }

        // Create order
        Order order = new Order();

        order.setUser(user.get());
        order.setDeliveryAddress(address.get());

        BigDecimal total = BigDecimal.ZERO;

        // Add products to order
        for (CartItem item : items) {

            OrderItem orderItem = new OrderItem();

            orderItem.setProduct(item.getProduct());
            orderItem.setProductName(item.getProduct().getName());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setPrice(item.getProduct().getPrice());
            orderItem.setOrder(order);

            order.getItems().add(orderItem);

            total = total.add(
                item.getProduct().getPrice()
                .multiply(BigDecimal.valueOf(item.getQuantity()))
            );
        }

        order.setTotalAmount(total);

        // Save order
        Order savedOrder = orderRepository.save(order);

        // Reduce inventory
        for (CartItem item : items) {

            Inventory inventory = inventoryRepository
                    .findByProductId(item.getProduct().getId()).get();

            inventory.setQuantity(
                    inventory.getQuantity() - item.getQuantity());

            inventoryRepository.save(inventory);
        }

        // Empty cart
        cart.getItems().clear();
        cartRepository.save(cart);

        return savedOrder;
    }
    
    public List<Order> getOrderHistory(Long userId) {

        Optional<User> user = userRepository.findById(userId);

        if (!user.isPresent()) {
        	throw new ResourceNotFoundException("User not found");
        }

        return orderRepository.findByUser_IdOrderByOrderDateDesc(userId);
    }
}