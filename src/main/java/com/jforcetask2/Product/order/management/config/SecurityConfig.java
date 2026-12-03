package com.jforcetask2.Product.order.management.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests(auth -> auth

                // Registration and Login
                .requestMatchers("/api/auth/register", "/api/auth/login").permitAll()

                // View products
                .requestMatchers(HttpMethod.GET, "/api/products/**")
                .hasAnyRole("USER", "ADMIN", "SUPER_ADMIN")

                // Add, update and enable/disable products
                .requestMatchers("/api/products/**")
                .hasAnyRole("ADMIN", "SUPER_ADMIN")

                // Category management
                .requestMatchers("/api/categories/**")
                .hasRole("SUPER_ADMIN")

                // Cart management
                .requestMatchers("/api/cart/**")
                .hasRole("USER")

                // Address management
                .requestMatchers("/api/addresses/**")
                .hasRole("USER")

                // Order management
                .requestMatchers("/api/orders/**")
                .hasRole("USER")

                // All other requests
                .anyRequest().authenticated()
            )

            .httpBasic(basic -> {});

        return http.build();
    }
}