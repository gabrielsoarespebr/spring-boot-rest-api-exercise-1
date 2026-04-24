package com.example.exercise_1.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.exercise_1.dto.ProductRequest;
import com.example.exercise_1.dto.ProductResponse;

@Service
public class ProductService {

    public List<ProductResponse> getProducts() {
        return List.of(
                new ProductResponse(1L, "Pragmatic Programmer", "books", 280.40),
                new ProductResponse(2L, "Algorithms and Data Structures in Java", "courses", 99.90)
        );
    }

    public ProductResponse createProduct(ProductRequest request) {
        return new ProductResponse(3L, request.getName(), request.getCategory(), request.getPrice());
    }
}
