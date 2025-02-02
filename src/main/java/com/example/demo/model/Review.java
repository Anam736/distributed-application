package com.example.demo.model;

import java.time.LocalDateTime;

/**
 * Represents a review for a product.
 */
public class Review {

    private Long productId;
    private String productName;
    private String userName;
    private String reviewText;
    private String date; // Format: "yyyy-MM-dd HH:mm:ss"

    // Default constructor
    public Review() {}

    // Parameterized constructor
    public Review(Long productId, String productName, String userName, String reviewText, String date) {
        this.productId = productId;
        this.productName = productName;
        this.userName = userName;
        this.reviewText = reviewText;
        this.date = date;
    }

    // Getters and Setters
    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getReviewText() {
        return reviewText;
    }

    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
