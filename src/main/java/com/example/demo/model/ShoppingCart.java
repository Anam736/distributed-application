package com.example.demo.model;

import com.example.demo.service.PriceCalculationService;
import java.util.HashMap;
import java.util.Map;
import java.math.BigDecimal;

/**
 * Represents a shopping cart that stores products and their quantities,
 * calculates the total price, and allows products to be added.
 */
public class ShoppingCart {

    /**
     * A map to store products and their quantities.
     * The key is the product, and the value is the quantity.
     */
    public Map<product, Integer> products = new HashMap<>();

    /**
     * Service to handle price calculations, including rounding.
     */
    private final PriceCalculationService priceCalculationService;

    /**
     * Constructs a new shopping cart with a specified price calculation service.
     *
     * @param priceCalculationService the service used for price rounding and calculations
     */
    public ShoppingCart(PriceCalculationService priceCalculationService) {
        this.priceCalculationService = priceCalculationService;
    }

    /**
     * Calculates the total price of all items in the shopping cart.
     * The total is computed as the sum of (product price × quantity) for all products in the cart.
     *
     * @return the total price of the cart after rounding
     */
    public BigDecimal getTotalPrice() {
        BigDecimal total = BigDecimal.ZERO;
        for (Map.Entry<product, Integer> entry : products.entrySet()) {
            BigDecimal productPrice = entry.getKey().getPrice(); // Get price as BigDecimal
            BigDecimal quantity = BigDecimal.valueOf(entry.getValue()); // Convert quantity to BigDecimal
            total = total.add(productPrice.multiply(quantity)); // price × quantity
        }
        return priceCalculationService.roundPrice(total); // Use PriceCalculationService to round the total
    }

    /**
     * Adds a product to the shopping cart.
     * If the product already exists in the cart, increments its quantity by 1.
     * Otherwise, adds the product with an initial quantity of 1.
     *
     * @param product the product to add to the cart
     */
    public void addProduct(product product) {
        if (products.containsKey(product)) {
            products.put(product, products.get(product) + 1); // Increment quantity if product exists
        } else {
            products.put(product, 1); // Add new product with quantity 1
        }
    }
}
