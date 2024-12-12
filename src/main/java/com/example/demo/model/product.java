package com.example.demo.model;

import jakarta.persistence.*;
import java.math.BigDecimal; // Import statement

/**
 * Represents a product entity with attributes like name, price, size, and color.
 * This class is mapped to the database using JPA annotations.
 */
@Entity
@NamedQuery(
        name = "Product.findByName",
        query = "SELECT p FROM product p WHERE LOWER(p.name) = LOWER(?1)"
)
public class product {

    /**
     * Unique identifier for the product, auto-generated.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Name of the product.
     */
    private String name;

    /**
     * Price of the product in Euros.
     */
    private BigDecimal price;

    /**
     * Size of the product (e.g., S, M, L, etc.).
     */
    private String size;

    /**
     * Color of the product (e.g., Red, Blue, Black, etc.).
     */
    private String color;

    /**
     * Default no-argument constructor for JPA.
     */
    public product() {
    }

    /**
     * Constructs a new product with the specified attributes.
     *
     * @param id    the unique identifier of the product
     * @param name  the name of the product
     * @param price the price of the product
     * @param size  the size of the product
     * @param color the color of the product
     */
    public product(Long id, String name, BigDecimal price, String size, String color) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.size = size;
        this.color = color;
    }

    /**
     * Gets the unique identifier of the product.
     *
     * @return the product ID
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the product.
     *
     * @param id the product ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets the name of the product.
     *
     * @return the product name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the product.
     *
     * @param name the product name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the price of the product.
     *
     * @return the product price
     */
    public BigDecimal getPrice() {
        return price;
    }

    /**
     * Sets the price of the product.
     *
     * @param price the product price
     */
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    /**
     * Gets the size of the product.
     *
     * @return the product size
     */
    public String getSize() {
        return size;
    }

    /**
     * Sets the size of the product.
     *
     * @param size the product size
     */
    public void setSize(String size) {
        this.size = size;
    }

    /**
     * Gets the color of the product.
     *
     * @return the product color
     */
    public String getColor() {
        return color;
    }

    /**
     * Sets the color of the product.
     *
     * @param color the product color
     */
    public void setColor(String color) {
        this.color = color;
    }
}
