package com.example.demo.Controller;
import com.example.demo.model.product;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;
@RestController
public class ProductController {
    private static final List<product> products = Arrays.asList(
            new product(1L, "T-Shirt", 19.99, "M", "Red"),
            new product(2L, "Jeans", 49.99, "L", "Blue"),
            new product(3L, "Jacket", 89.99, "S", "Black"),
            new product(4L, "Sneakers", 59.99, "42", "White"),
            new product(5L, "Hat", 14.99, "One Size", "Green")
    );

    // Endpoint to get all products
    @GetMapping("/products")
    public List<product> getAllProducts() {
        return products;
    }
}
