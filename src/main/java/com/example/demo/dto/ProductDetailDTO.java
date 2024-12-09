package com.example.demo.dto;

import com.example.demo.model.product;

public class ProductDetailDTO {
    private product product;
    private int stock;
    private boolean isSoldOut;

    // Constructor
    public ProductDetailDTO(product product, int stock, boolean b) {
        this.product = product;
        this.stock = stock;
        this.isSoldOut = stock <= 0;
    }

    // Getters and Setters
    public product getProduct() {
        return product;
    }

    public void setProduct(product product) {
        this.product = product;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
        this.isSoldOut = stock <= 0; // Update sold-out status
    }

    public boolean isSoldOut() {
        return isSoldOut;
    }
}
