package com.example.demo.service;

import com.example.demo.model.ShoppingCart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AddToCartFacade {

    @Autowired
    private InventoryService inventoryService;

    @Autowired
    private ShoppingCartService shoppingCartService;  // Changed to ShoppingCartService

    public ShoppingCart addToCart(Long productId) {
        // Check the available stock from InventoryService
        int availableStock = inventoryService.getStockForProductId(productId, (int) (Math.random() * 10) + 5);

        // If there is no stock left, throw an exception or return null
        if (availableStock <= 0) {
            throw new IllegalStateException("Product is sold out");
        }

        // Call ShoppingCartService to add the product to the cart
        shoppingCartService.addProductToCart(productId);

        // Return the updated shopping cart
        return shoppingCartService.getCart();
    }
}
