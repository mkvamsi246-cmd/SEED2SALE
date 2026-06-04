package com.seed2sale.backend.dto;

// A Data Transfer Object (DTO) for handling login requests
public class LoginRequest {
    private String username;
    private String password;

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}