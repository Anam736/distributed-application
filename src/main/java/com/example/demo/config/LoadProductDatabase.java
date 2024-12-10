
package com.example.demo.config;

import com.example.demo.model.product;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.InventoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.CommandLineRunner;

import java.util.Arrays;

    @Configuration
    public class LoadProductDatabase {

        private static final Logger logger = LoggerFactory.getLogger(LoadProductDatabase.class);

        @Bean
        CommandLineRunner initDatabase(ProductRepository productRepository, InventoryService inventoryService) {
            return args -> {
                // Hardcoded products
                product[] products = {
                        new product(null, "T-Shirt", 19.99, "M", "Red"),
                        new product(null, "Jeans", 39.99, "L", "Blue"),
                        new product(null, "Sweater", 29.99, "M", "Green"),
                        new product(null, "Jacket", 59.99, "L", "Black"),
                        new product(null, "Sneakers", 49.99, "42", "White"),
                        new product(null, "Backpack", 24.99, "One Size", "Gray"),
                        new product(null, "Hat", 9.99, "One Size", "Black"),
                        new product(null, "Scarf", 14.99, "One Size", "Yellow"),
                        new product(null, "Watch", 99.99, "One Size", "Silver"),
                        new product(null, "Sunglasses", 19.99, "One Size", "Brown")
                };

                // Save products and set inventory
                Arrays.stream(products).forEach(product -> {
                    product savedProduct = productRepository.save(product);
                    inventoryService.getStockForProductId(savedProduct.getId(), (int) (Math.random() * 10) + 5); // Random stock 5-15
                    logger.info("Added Product: {}", savedProduct);
                });
            };
        }
    }


