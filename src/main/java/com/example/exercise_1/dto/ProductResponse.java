package com.example.exercise_1.dto;

public class ProductResponse {

    private Long id;
    private String name;
    private String category;
    private double price;

    public ProductResponse(Long id, String name, String category, Double price) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getCategory() {
        return this.category;
    }

    public double getPrice() {
        return this.price;
    }
}
