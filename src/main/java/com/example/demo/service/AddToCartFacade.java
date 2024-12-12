package com.example.demo.service;

import com.example.demo.model.ShoppingCart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * A facade service for adding products to the shopping cart.
 * It handles inventory checks and delegates cart operations to the appropriate services.
 */
@Service
public class AddToCartFacade {

    /**
     * Service to manage inventory, including stock checks.
     */
    @Autowired
    private InventoryService inventoryService;

    /**
     * Service to manage shopping cart operations, such as adding products to the cart.
     */
    @Autowired
    private ShoppingCartService shoppingCartService;

    /**
     * Adds a product to the shopping cart by its ID.
     *
     * <p>Before adding, it checks the available stock for the product using the InventoryService.
     * If the stock is zero or less, an exception is thrown.
     * If the product is successfully added, the updated shopping cart is returned.</p>
     *
     * @param productId the ID of the product to add to the cart
     * @return the updated {@link ShoppingCart}
     * @throws IllegalStateException if the product is sold out (no stock available)
     */
    public ShoppingCart addToCart(Long productId) {
        // Check the available stock from InventoryService
        int availableStock = inventoryService.getStockForProductId(productId, (int) (Math.random() * 10) + 5);

        // If there is no stock left, throw an exception
        if (availableStock <= 0) {
            throw new IllegalStateException("Product is sold out");
        }

        // Call ShoppingCartService to add the product to the cart
        shoppingCartService.addProductToCart(productId);

        // Return the updated shopping cart
        return shoppingCartService.getCart();
    }
}
