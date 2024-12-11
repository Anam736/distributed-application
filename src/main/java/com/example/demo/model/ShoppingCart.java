package com.example.demo.model;

import com.example.demo.service.PriceCalculationService;

import java.util.HashMap;
import java.util.Map;
import java.math.BigDecimal;


public class ShoppingCart {
    // Map to store the products and their quantities
    public Map<product, Integer> products = new HashMap<>();
    private final PriceCalculationService priceCalculationService;

    public ShoppingCart(PriceCalculationService priceCalculationService) {
        this.priceCalculationService = priceCalculationService;
    }

    // Method to calculate the total price of the cart
    public BigDecimal getTotalPrice() {
        BigDecimal total = BigDecimal.ZERO;
        for (Map.Entry<product, Integer> entry : products.entrySet()) {
            BigDecimal productPrice = entry.getKey().getPrice(); // Get price as BigDecimal
            BigDecimal quantity = BigDecimal.valueOf(entry.getValue()); // Convert quantity to BigDecimal
            total = total.add(productPrice.multiply(quantity)); // price * quantity
        }
        return priceCalculationService.roundPrice(total); // Use PriceCalculationService to round the total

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
