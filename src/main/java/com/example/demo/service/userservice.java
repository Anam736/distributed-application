package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class userservice {

    public Long getCurrentUserId() {
        // Simulating a hardcoded user ID
        return 12345L;
    }
}
