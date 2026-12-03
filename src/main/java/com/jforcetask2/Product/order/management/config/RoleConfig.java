package com.jforcetask2.Product.order.management.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.jforcetask2.Product.order.management.entity.Role;
import com.jforcetask2.Product.order.management.repository.RoleRepository;

@Component
public class RoleConfig implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public void run(String... args) {

        if (!roleRepository.findByName("USER").isPresent()) {
            roleRepository.save(new Role("USER"));
        }

        if (!roleRepository.findByName("ADMIN").isPresent()) {
            roleRepository.save(new Role("ADMIN"));
        }

        if (!roleRepository.findByName("SUPER_ADMIN").isPresent()) {
            roleRepository.save(new Role("SUPER_ADMIN"));
        }
    }
}