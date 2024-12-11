
package com.example.demo.config;
import java.math.BigDecimal; // Import statement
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
                        new product(null, "T-Shirt", new BigDecimal("19.99"), "M", "Red"),
                        new product(null, "Jeans", new BigDecimal("39.99"), "L", "Blue"),
                        new product(null, "Sweater", new BigDecimal("29.99"), "M", "Green"),
                        new product(null, "Jacket", new BigDecimal("59.99"), "L", "Black"),
                        new product(null, "Sneakers", new BigDecimal("49.99"), "42", "Blue"),
                        new product(null, "Backpack", new BigDecimal("24.99"), "One Size", "Blue"),
                        new product(null, "Hat", new BigDecimal("9.99"), "One Size", "Black"),
                        new product(null, "Scarf", new BigDecimal("14.99"), "One Size", "Black"),
                        new product(null, "Watch", new BigDecimal("99.99"), "One Size", "Red"),
                        new product(null, "Sunglasses", new BigDecimal("19.99"), "One Size", "Red"),
                        new product(null, "headband", new BigDecimal("19.79"), "One Size", "blue"),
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


