package com.example.session18_bai2.dto;


import lombok.Data;

@Data
public class RegisterRequest {
    private String username;
    private String password;
    private String role; // ADMIN, STAFF, CUSTOMER
}
