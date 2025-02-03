package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class EmailService {
    public void sendEMail(String userId) {
        // Simulate sending an email
        System.out.println("Sending email to user: " + userId);
    }
}

