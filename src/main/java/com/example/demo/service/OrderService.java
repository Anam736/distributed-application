package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private userservice userService;  // ✅ Injecting UserService

    public String finalizeOrder(Long userId) {
//        Long userId = userService.getCurrentUserId();
        return "Your order has been successfully placed! (User ID: " + userId + ")";
    }
}
