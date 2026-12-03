package com.jforcetask2.Product.order.management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.jforcetask2.Product.order.management.dto.AddressDTO;
import com.jforcetask2.Product.order.management.entity.Address;
import com.jforcetask2.Product.order.management.service.AddressService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/addresses")
public class AddressController {

    @Autowired
    private AddressService addressService;

    // Add address
    @PostMapping("/{userId}")
    public Address addAddress(
            @PathVariable Long userId,
            @Valid @RequestBody AddressDTO request) {

        return addressService.addAddress(userId, request);
    }

    // View user's addresses
    @GetMapping("/{userId}")
    public List<Address> getAddresses(@PathVariable Long userId) {

        return addressService.getAddresses(userId);
    }
}