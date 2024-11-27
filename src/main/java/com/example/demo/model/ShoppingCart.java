package com.example.demo.model;

import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {
    // Map to store the products and their quantities
    public Map<product, Integer> products = new HashMap<>();

    // Method to calculate the total price of the cart
    public double getTotalPrice() {
        double total = 0.0;
        for (Map.Entry<product, Integer> entry : products.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue(); // price * quantity
        }
        return total;
    }

    // Method to add a product to the cart
    public void addProduct(product product) {
        if (products.containsKey(product)) {
            products.put(product, products.get(product) + 1); // Increment quantity if product exists
        } else {
            products.put(product, 1); // Add new product with quantity 1
        }
    }
}
