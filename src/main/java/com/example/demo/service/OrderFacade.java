package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderFacade {

    @Autowired
    private OrderService orderService;

    @Autowired
    private userservice userService;
    @Autowired
    private OrderAdaptorService orderAdapter;


    public String placeOrder() {
        Long userId = userService.getCurrentUserId();
        String orderConfirmation = orderService.finalizeOrder(userId);
        orderAdapter.sendOrderConfirmationEmail(userId, orderConfirmation);
        return orderConfirmation;

    }
}
