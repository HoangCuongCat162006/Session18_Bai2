package com.example.session18_bai2.repository;


import com.example.session18_bai2.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // JpaRepository đã có sẵn: findAll, findById, save, deleteById
}