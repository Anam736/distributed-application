package com.example.demo.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class InventoryService {
    private final Map<Long, Integer> inventory = new HashMap<>();

    // Initialize stock for products
    public InventoryService() {
        inventory.put(1L, 10); // T-Shirt
        inventory.put(2L, 5);  // Jeans
        inventory.put(3L, 8);  // Sweater
        inventory.put(4L, 15); // Jacket
        inventory.put(5L, 20); // Sneakers
        inventory.put(6L, 10); // Backpack
        inventory.put(7L, 12); // Backpack
        inventory.put(8L, 9); // Backpack
        inventory.put(9L, 13); // Backpack
        inventory.put(10L, 3); // Backpack
        inventory.put(11L, 5); // Backpack
    }

    // Get stock for a specific product
    public int getStockForProductId(Long productId, int i) {
        return inventory.getOrDefault(productId, 0);
    }

    // Reduce stock for a specific product
    public boolean reduceStockForProductId(Long productId) {
        int currentStock = getStockForProductId(productId, (int) (Math.random() * 10) + 5);
        if (currentStock > 0) {
            inventory.put(productId, currentStock - 1);
            return true; // Stock successfully reduced
        }
        return false; // Stock not available
    }

    // Update stock for a specific product (e.g., restock)
    public void updateStockForProductId(Long productId, int newStock) {
        if (newStock >= 0) {
            inventory.put(productId, newStock);
        } else {
            throw new IllegalArgumentException("Stock count cannot be negative.");
        }
    }


}
