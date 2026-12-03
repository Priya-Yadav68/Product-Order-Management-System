package com.jforcetask2.Product.order.management.service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jforcetask2.Product.order.management.dto.AuthResponseDTO;
import com.jforcetask2.Product.order.management.dto.LoginRequestDTO;
import com.jforcetask2.Product.order.management.dto.RegisterRequestDTO;
import com.jforcetask2.Product.order.management.entity.Role;
import com.jforcetask2.Product.order.management.entity.User;
import com.jforcetask2.Product.order.management.repository.RoleRepository;
import com.jforcetask2.Product.order.management.repository.UserRepository;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Registration
    public AuthResponseDTO register(RegisterRequestDTO request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        Optional<Role> roleOptional = roleRepository.findByName("USER");

        Role role;

        if (roleOptional.isPresent()) {
            role = roleOptional.get();
        } else {
            role = new Role("USER");
            role = roleRepository.save(role);
        }

        Set<Role> roles = new HashSet<>();
        roles.add(role);

        user.setRoles(roles);

        userRepository.save(user);

        return new AuthResponseDTO(
                "Registration successful",
                user.getId(),
                user.getEmail(),
                "USER"
        );
    }

    // Login
    public AuthResponseDTO login(LoginRequestDTO request) {

        Optional<User> userOptional =
                userRepository.findByEmail(request.getEmail());

        if (!userOptional.isPresent()) {
            throw new RuntimeException("Invalid email or password");
        }

        User user = userOptional.get();

        if (!passwordEncoder.matches(
                request.getPassword(), user.getPassword())) {

            throw new RuntimeException("Invalid email or password");
        }

        String role = user.getRoles().iterator().next().getName();

        return new AuthResponseDTO(
                "Login successful",
                user.getId(),
                user.getEmail(),
                role
        );
    }
}