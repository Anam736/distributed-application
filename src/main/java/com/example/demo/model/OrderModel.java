package com.example.demo.model;

import java.math.BigDecimal;

public class OrderModel {
    private BigDecimal totalPrice;
    private int userId;

    // Constructor
    public OrderModel(BigDecimal totalPrice, int userId) {
        this.totalPrice = totalPrice;
        this.userId = userId;
    }

    // Getters and Setters
    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
}

