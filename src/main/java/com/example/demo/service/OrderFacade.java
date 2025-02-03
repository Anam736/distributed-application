package com.example.demo.service;

import com.example.demo.model.OrderModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class OrderFacade {
    private OrderService orderService;
    private userservice userService;

    public OrderFacade(OrderService orderService, userservice userService) {
        this.orderService = orderService;
        this.userService = userService;
    }

    public OrderModel finalizeOrder(BigDecimal totalPrice) {
        int userId = userService.getCurrentUserId().intValue(); // Fetch the user ID
        return orderService.finalizeOrder(totalPrice, userId); // Finalize the order with the price and userId
    }
}

