package com.example.session18_bai2.service;

import com.example.session18_bai2.dto.ProductRequest;
import com.example.session18_bai2.entity.Product;
import com.example.session18_bai2.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    // Hàm lấy danh sách tất cả sản phẩm
    public List<Product> getAll() {
        return productRepository.findAll();
    }

    // Hàm thêm sản phẩm mới
    public Product create(ProductRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setSize(request.getSize());
        product.setToppings(request.getToppings());
        return productRepository.save(product);
    }

    // Hàm sửa thông tin sản phẩm theo id
    public Product update(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm id: " + id));
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setSize(request.getSize());
        product.setToppings(request.getToppings());
        return productRepository.save(product);
    }

    // Hàm xóa sản phẩm theo id
    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy sản phẩm id: " + id);
        }
        productRepository.deleteById(id);
    }
}