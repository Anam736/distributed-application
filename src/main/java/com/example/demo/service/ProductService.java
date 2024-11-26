package com.example.demo.service;

import com.example.demo.model.product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductService {
    public static final List<product> products = new ArrayList<>();

    // Constructor to add some initial products (Optional)
    public ProductService() {
        products.add(new product(1L, "T-Shirt", 19.99, "M", "Red"));
        products.add(new product(2L, "Jeans", 49.99, "L", "Blue"));
        products.add(new product(3L, "Jacket", 89.99, "S", "Black"));
        products.add(new product(4L, "Sneakers", 59.99, "42", "White"));
        products.add(new product(5L, "Hat", 14.99, "One Size", "Green"));
    }

    // Get all products
    //public List<product> getAllProducts() {
        //return products;
    //}
    public List<product> getAllProducts() {
        System.out.println("Fetching all products: " + products);
        return products; // Make sure this list is not null or empty
    }


    // Get a product by ID
    public product getProductById(Long id) {
        Optional<product> product = products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
        return product.orElse(null); // Return null if not found
    }

    // Add a new product (checking for duplicates)
    public product addProduct(String name, String color, double price, String size) {
        // Check for duplicates by name and color
        for (product p : products) {
            if (p.getName().equalsIgnoreCase(name) && p.getColor().equalsIgnoreCase(color)) {
                throw new IllegalArgumentException("Product already exists");
            }
        }

        // Create a new product and add it
        long id = products.size() + 1L;  // Generate a simple ID
        product newProduct = new product(id, name, price, size, color);
        products.add(newProduct);
        return newProduct;
    }

    // Filter products by color and name
    public List<product> getFilteredProducts(String color, String name) {
        return products.stream()
                .filter(product -> (color == null || product.getColor().equalsIgnoreCase(color)) &&
                        (name == null || product.getName().equalsIgnoreCase(name)))
                .toList();
    }

    // Get black products
    public List<product> getBlackProducts() {
        return products.stream()
                .filter(product -> "Black".equalsIgnoreCase(product.getColor()))
                .toList();
    }

    // Get green products
    public List<product> getGreenProducts() {
        return products.stream()
                .filter(product -> "Green".equalsIgnoreCase(product.getColor()))
                .toList();
    }

    // Get T-Shirts
    public List<product> getTShirts() {
        return products.stream()
                .filter(product -> "T-Shirt".equalsIgnoreCase(product.getName()))
                .toList();
    }
    public List<product> deleteProductById(Long id) {
        Optional<product> product = products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();

        if (product.isPresent()) {
            products.remove(product.get());
            return products;  // Return the updated list of products after deletion
        } else {
            return null;  // Return null if the product is not found
        }
    }
    public product updateProduct(product updatedProduct) {
        Optional<product> existingProduct = products.stream()
                .filter(p -> p.getId().equals(updatedProduct.getId()))
                .findFirst();

        if (existingProduct.isPresent()) {
            product p = existingProduct.get();
            p.setName(updatedProduct.getName());
            p.setColor(updatedProduct.getColor());
            p.setPrice(updatedProduct.getPrice());
            p.setSize(updatedProduct.getSize());
            return p; // Return the updated product
        } else {
            return null; // Return null if the product with given ID is not found
        }
    }



}
