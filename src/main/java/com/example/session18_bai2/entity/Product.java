package com.example.session18_bai2.entity;


import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;         // Tên sản phẩm
    private String description;  // Mô tả
    private BigDecimal price;    // Giá
    private String size;         // Kích cỡ: S, M, L
    private String toppings;     // Topping: trân châu, thạch...
}