package com.example.demo.service;

import com.example.demo.model.product;
import com.example.demo.model.ShoppingCart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.service.PriceCalculationService;


@Service
public class ShoppingCartService {

    private final ShoppingCart shoppingCart;

    @Autowired
    private ProductService productService;

    @Autowired
    private InventoryService inventoryService;

    @Autowired
    private PriceCalculationService priceCalculationService;


    // Constructor Injection of ShoppingCart, passing PriceCalculationService to it
    public ShoppingCartService(PriceCalculationService priceCalculationService) {
        this.shoppingCart = new ShoppingCart(priceCalculationService); // Spring will inject the service
    }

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


    public ShoppingCart getCart() {
        return shoppingCart;
    }
}
