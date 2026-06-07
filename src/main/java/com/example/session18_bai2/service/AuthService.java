package com.example.session18_bai2.service;

import com.example.session18_bai2.config.JwtUtil;
import com.example.session18_bai2.dto.AuthResponse;
import com.example.session18_bai2.dto.LoginRequest;
import com.example.session18_bai2.dto.RegisterRequest;
import com.example.session18_bai2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import com.example.session18_bai2.entity.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    // Hàm đăng ký tài khoản mới
    public String register(RegisterRequest request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            return "Username đã tồn tại!";
        }
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword())); // Mã hóa trước khi lưu
        user.setRole(request.getRole().toUpperCase());
        userRepository.save(user);
        return "Đăng ký thành công!";
    }

    // Hàm đăng nhập và trả về JWT token
    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy user!"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Sai mật khẩu!");
        }

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole());
        return new AuthResponse(token, user.getRole());
    }
}
