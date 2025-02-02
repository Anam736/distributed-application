package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

     // ✅ Injecting UserService

    public String finalizeOrder(Long userId) {
//        Long userId = userService.getCurrentUserId();
//        String userName = userService.getUserName(userId);  // Circular dependency here

        return "Your order has been successfully placed! (User ID: " + userId + ")";
    }
}
