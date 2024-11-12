package com.example.demo.Controller;
import com.example.demo.model.product;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@RestController
public class ProductController {
    private static final List<product> products = Arrays.asList(
            new product(1L, "T-Shirt", 19.99, "M", "Red"),
            new product(2L, "Jeans", 49.99, "L", "Blue"),
            new product(3L, "Jacket", 89.99, "S", "Black"),
            new product(4L, "Sneakers", 59.99, "42", "White"),
            new product(5L, "Hat", 14.99, "One Size", "Green")
    );
    private product getProductById(Long id) {
        Optional<product> product = products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
        return product.orElse(null);
    }

    @GetMapping("/products")
    public List<product> getAllProducts() {
        return products;
    }
    @GetMapping("/products/{id}")
    public product getProductDetails(@PathVariable Long id) {
        product product = getProductById(id);
        if (product == null) {
            throw new RuntimeException("Product with id " + id + " not found");
        }
        return product;
    }
}
