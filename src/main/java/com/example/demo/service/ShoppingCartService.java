package com.example.demo.service;

import com.example.demo.model.product;
import com.example.demo.model.ShoppingCart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.service.PriceCalculationService;

/**
 * Service class for managing shopping cart operations.
 * This class handles adding products to the cart, reducing stock, and calculating prices.
 */
@Service
public class ShoppingCartService {

    private final ShoppingCart shoppingCart;

    @Autowired
    private ProductService productService;

    @Autowired
    private InventoryService inventoryService;

    @Autowired
    private PriceCalculationService priceCalculationService;

    /**
     * Constructor to initialize the ShoppingCartService.
     * This constructor injects the PriceCalculationService and initializes the shopping cart.
     *
     * @param priceCalculationService The service used for price calculations.
     */
    public ShoppingCartService(PriceCalculationService priceCalculationService) {
        this.shoppingCart = new ShoppingCart(priceCalculationService); // Spring will inject the service
    }

    /**
     * Adds a product to the shopping cart after checking if it is in stock.
     *
     * @param productId The ID of the product to be added to the cart.
     */
    public void addProductToCart(Long productId) {
        product product = productService.getProductById(productId);
        if (product != null) {
            boolean stockAvailable = inventoryService.reduceStockForProductId(productId);
            if (stockAvailable) {
                shoppingCart.addProduct(product);
                System.out.println("Product added to cart.");
            } else {
                System.out.println("Product out of stock!");
            }
        } else {
            System.out.println("Product not found.");
        }
    }

    /**
     * Retrieves the current shopping cart.
     *
     * @return The current shopping cart.
     */
    public ShoppingCart getCart() {
        return shoppingCart;
    }
}
