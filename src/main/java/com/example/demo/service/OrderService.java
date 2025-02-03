package com.example.demo.service;

import com.example.demo.model.OrderModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class OrderService {
    public OrderModel finalizeOrder(BigDecimal totalPrice, int userId) {
        return new OrderModel(totalPrice, userId);
    }

    public OrderModel getOrderForUserId(int userId) {
        // Placeholder for fetching the most recent order
        return new OrderModel(BigDecimal.ZERO, userId);  // Simulating with zero price
    }
}

