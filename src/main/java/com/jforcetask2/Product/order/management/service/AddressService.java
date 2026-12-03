package com.jforcetask2.Product.order.management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jforcetask2.Product.order.management.dto.AddressDTO;
import com.jforcetask2.Product.order.management.entity.Address;
import com.jforcetask2.Product.order.management.entity.User;
import com.jforcetask2.Product.order.management.exception.ResourceNotFoundException;
import com.jforcetask2.Product.order.management.repository.AddressRepository;
import com.jforcetask2.Product.order.management.repository.UserRepository;

@Service
public class AddressService {

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private UserRepository userRepository;

    // Add address
    public Address addAddress(Long userId, AddressDTO request) {

        Optional<User> userOptional = userRepository.findById(userId);

        if (!userOptional.isPresent()) {
            throw new RuntimeException("User not found");
        }

        Address address = new Address();

        address.setFullName(request.getFullName());
        address.setPhone(request.getPhone());
        address.setAddressLine(request.getAddressLine());
        address.setUser(userOptional.get());

        return addressRepository.save(address);
    }

    // View user's addresses
    public List<Address> getAddresses(Long userId) {

        Optional<User> userOptional = userRepository.findById(userId);

        if (!userOptional.isPresent()) {
        	throw new ResourceNotFoundException("Address not found");
        }

        return addressRepository.findByUser_Id(userId);
    }
}