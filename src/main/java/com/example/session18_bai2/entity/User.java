package com.example.session18_bai2.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;  // Lưu dạng BCrypt

    @Column(nullable = false)
    private String role;      // "ADMIN", "STAFF", "CUSTOMER"
}