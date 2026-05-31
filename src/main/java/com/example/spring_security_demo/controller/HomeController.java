package com.example.spring_security_demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    // Anyone can access this
    @GetMapping("/public")
    public String publicEndpoint() {
        return "Welcome! This content is accessible to everyone.";
    }

    // Only authenticated users can access this
    @GetMapping("/secured")
    public String securedEndpoint() {
        return "Hello! You see this because you are successfully authenticated.";
    }

    // Only users with the 'ADMIN' role can access this
    @GetMapping("/admin")
    public String adminEndpoint() {
        return "Welcome, Admin! This is a highly restricted area.";
    }
}