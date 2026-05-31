package com.example.spring_security_demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

 // Enables Spring Security's web security support
public class SecurityConfig {

    // 1. Define the Security Filter Chain (Authorization Rules)
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Disabling CSRF for testing via API clients like Postman
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/public").permitAll()                // Completely public
                        .requestMatchers("/admin").hasRole("ADMIN")            // Only for ADMIN role
                        .anyRequest().authenticated()                          // Anything else requires login
                )
                // Enables HTTP Basic Authentication (good for API testing)
                .httpBasic(Customizer.withDefaults())
                // Enables a default HTML Form Login page if accessed via a browser
                .formLogin(Customizer.withDefaults());

        return http.build();
    }

    // 2. Define Users and Passwords (Authentication)
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        // Creating a regular user
        UserDetails user = User.builder()
                .username("user")
                .password(passwordEncoder.encode("password"))
                .roles("USER")
                .build();

        // Creating an admin user
        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin123"))
                .roles("ADMIN")
                .build();

        // Saving them in memory
        return new InMemoryUserDetailsManager(user, admin);
    }

    // 3. Define a Password Encoder (Mandatory in modern Spring Security)
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}