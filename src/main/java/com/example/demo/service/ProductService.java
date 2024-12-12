package com.example.demo.service;

import com.example.demo.model.product;
import com.example.demo.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Service class to manage product-related operations.
 * This class handles product retrieval, addition, updating, deletion, and filtering.
 */
@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public static final List<product> products = new ArrayList<>();

    /**
     * Retrieves a list of all products from the repository.
     *
     * @return A list of all products.
     */
    public List<product> getAllProducts() {
        return productRepository.findAll();
    }

    /**
     * Retrieves a product by its ID.
     *
     * @param id The ID of the product to retrieve.
     * @return The product with the specified ID, or null if not found.
     */
    public product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    /**
     * Adds a new product to the repository after checking for duplicates based on name and color.
     *
     * @param name  The name of the product.
     * @param color The color of the product.
     * @param price The price of the product.
     * @param size  The size of the product.
     * @return The newly added product.
     * @throws IllegalArgumentException if a product with the same name and color already exists.
     */
    public product addProduct(String name, String color, BigDecimal price, String size) {
        if (productRepository.existsByNameAndColor(name, color)) {
            throw new IllegalArgumentException("Product with the same name and color already exists");
        }
        product newProduct = new product();
        newProduct.setName(name);
        newProduct.setColor(color);
        newProduct.setPrice(price);
        newProduct.setSize(size);
        return productRepository.save(newProduct);
    }

    /**
     * Filters products by color and name. This method is currently not implemented.
     *
     * @param color The color to filter products by.
     * @param name  The name to filter products by.
     * @return A list of filtered products.
     */
    public List<product> getFilteredProducts(String color, String name) {
        return null;
    }

    /**
     * Retrieves products by their color.
     *
     * @param color The color to filter products by.
     * @return A list of products that match the specified color.
     */
    public List<product> getProductsByColor(String color) {
        return productRepository.findByColor(color);
    }

    /**
     * Retrieves all products with the color "Green".
     *
     * @return A list of green-colored products.
     */
    public List<product> getGreenProducts() {
        return productRepository.findByColor("Green");
    }

    /**
     * Retrieves all products with the name "T-Shirt".
     *
     * @return A list of T-Shirt products.
     */
    public List<product> getTShirts() {
        return productRepository.findByName("T-Shirt");
    }

    /**
     * Retrieves all products with the color "Black".
     *
     * @return A list of black-colored products.
     */
    public List<product> getBlackProducts() {
        return productRepository.findByColor("Black");
    }

    /**
     * Retrieves products by their name, ignoring case.
     *
     * @param name The name to filter products by.
     * @return A list of products that match the specified name.
     */
    public List<product> getProductsByName(String name) {
        return productRepository.findByNameIgnoreCase(name);
    }

    /**
     * Deletes a product by its ID.
     *
     * @param id The ID of the product to delete.
     * @return The updated list of products after deletion.
     */
    public List<product> deleteProductById(Long id) {
        productRepository.deleteById(id);
        return productRepository.findAll(); // Return the updated list of products
    }

    /**
     * Retrieves a page of products with pagination.
     *
     * @param pageable The pagination details.
     * @return A page of products.
     */
    public Page<product> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable); // Pagination is handled here
    }

    /**
     * Updates the details of an existing product.
     *
     * @param updatedProduct The product with updated details.
     * @return The updated product if found, or null if the product is not found.
     */
    public product updateProduct(product updatedProduct) {
        Optional<product> existingProduct = productRepository.findById(updatedProduct.getId());
        if (existingProduct.isPresent()) {
            product p = existingProduct.get();
            p.setName(updatedProduct.getName());
            p.setColor(updatedProduct.getColor());
            p.setPrice(updatedProduct.getPrice());
            p.setSize(updatedProduct.getSize());
            return productRepository.save(p);
        }
        return null; // Return null if not found
    }
}
