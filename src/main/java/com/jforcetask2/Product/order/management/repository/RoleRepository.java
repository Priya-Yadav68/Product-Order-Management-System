package com.jforcetask2.Product.order.management.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jforcetask2.Product.order.management.entity.Role;



public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(String name);

}
