package com.example.session18_bai2.controller;

import com.example.session18_bai2.dto.AuthResponse;
import com.example.session18_bai2.dto.LoginRequest;
import com.example.session18_bai2.dto.RegisterRequest;
import com.example.session18_bai2.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // Hàm gọi service đăng ký
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    // Hàm gọi service đăng nhập — trả về token
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
