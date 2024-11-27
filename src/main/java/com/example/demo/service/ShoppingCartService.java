package com.example.demo.service;

import com.example.demo.model.product;
import com.example.demo.model.ShoppingCart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service  // Ensure this annotation is present
public class ShoppingCartService {

    private final ShoppingCart shoppingCart = new ShoppingCart();

    @Autowired
    private ProductService productService;

    // Method to add a product to the cart
    public void addProductToCart(Long productId) {
        product product = productService.getProductById(productId);
        if (product != null) {
            shoppingCart.addProduct(product);
        }
    }

    // Method to get the current shopping cart
    public ShoppingCart getCart() {
        return shoppingCart;
    }
}
