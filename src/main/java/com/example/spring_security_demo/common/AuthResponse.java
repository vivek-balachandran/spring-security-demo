package com.example.spring_security_demo.common;

public class AuthResponse {
    private final String jwt;

    public AuthResponse(String jwt) { this.jwt = jwt; }

    public String getJwt() { return jwt; }
}
