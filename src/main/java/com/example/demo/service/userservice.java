package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class userservice {
    @Autowired
    private OrderService orderService;
    public Long getCurrentUserId() {
        // Simulating a hardcoded user ID
        return 12345L;
    }
//    public String getUserName(Long userId) {
//        // Example method that depends on OrderService
//        return "User_" + userId + "_OrderStatus: " + orderService.finalizeOrder(userId);
//    }
}
