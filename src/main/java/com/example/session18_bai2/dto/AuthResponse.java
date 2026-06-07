package com.example.session18_bai2.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponse {
    private String token;   // JWT trả về cho client
    private String role;    // Role của user
}
