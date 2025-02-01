package com.example.demo.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * Service class to manage inventory operations for products.
 * This class provides functionalities to retrieve, reduce, and update stock levels
 * for various products identified by their IDs.
 */
@Service
public class InventoryService {
    /**
     * Map to store product IDs and their corresponding stock levels.
     */
    private final Map<Long, Integer> inventory = new HashMap<>();


    /**
     * Constructor to initialize the inventory with predefined stock levels for products.
     */
    public InventoryService() {
        inventory.put(1L, 10); // T-Shirt
        inventory.put(2L, 5);  // Jeans
        inventory.put(3L, 8);  // Sweater
        inventory.put(4L, 15); // Jacket
        inventory.put(5L, 20); // Sneakers
        inventory.put(6L, 10); // Backpack
        inventory.put(7L, 12); // Headband
        inventory.put(8L, 9);  // Scarf
        inventory.put(9L, 13); // Watch
        inventory.put(10L, 3); // Sunglasses
        inventory.put(11L, 5); // Hat
    }

    /**
     * Retrieves the current stock level for a specific product by its ID.
     *
     * @param productId The ID of the product whose stock is to be retrieved.
     * @param i A randomly generated number to simulate dynamic stock retrieval (not currently used).
     * @return The stock level of the specified product, or 0 if the product is not in the inventory.
     */
    public int getStockForProductId(Long productId, int i) {
        return inventory.getOrDefault(productId, 0);
    }

    /**
     * Reduces the stock level for a specific product by 1.
     *
     * @param productId The ID of the product whose stock is to be reduced.
     * @return {@code true} if the stock was successfully reduced, or {@code false} if the stock is unavailable.
     */
    public boolean reduceStockForProductId(Long productId) {
        int currentStock = getStockForProductId(productId, (int) (Math.random() * 10) + 5);
        if (currentStock > 0) {
            inventory.put(productId, currentStock - 1);
            return true; // Stock successfully reduced
        }
        return false; // Stock not available
    }

    /**
     * Updates the stock level for a specific product.
     * This method can be used to restock products or set a specific stock level.
     *
     * @param productId The ID of the product whose stock is to be updated.
     * @param newStock The new stock level to be set. Must be non-negative.
     * @throws IllegalArgumentException if the provided stock level is negative.
     */
    public void updateStockForProductId(Long productId, int newStock) {
        if (newStock >= 0) {
            inventory.put(productId, newStock);
        } else {
            throw new IllegalArgumentException("Stock count cannot be negative.");
        }
    }
}
