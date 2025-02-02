package com.example.demo.service;

import org.springframework.stereotype.Component;

@Component
public class OrderAdaptorService {


        // Simulate sending an email confirmation
        public void sendOrderConfirmationEmail(Long userId, String orderDetails) {
            System.out.println("📧 Email sent to User ID " + userId + ": " + orderDetails);
        }
    }

