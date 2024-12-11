package com.example.demo.model;
import jakarta.persistence.*;
import java.math.BigDecimal; // Import statement

@Entity
@NamedQuery(name = "Product.findByName", query = "SELECT p FROM product p WHERE" +
        " LOWER(p.name) = LOWER(?1)")

public class product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String name;
        private BigDecimal price;
        private String size;
        private String color;

    public product() {
    }
        // Constructor
        public product(Long id, String name, BigDecimal price, String size, String color) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.size = size;
            this.color = color;
        }



    // Getters and Setters
        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public BigDecimal getPrice() {
            return price;
        }

        public void setPrice(BigDecimal price) {
            this.price = price;
        }

        public String getSize() {
            return size;
        }

        public void setSize(String size) {
            this.size = size;
        }

        public String getColor() {
            return color;
        }

        public void setColor(String color) {
            this.color = color;
        }
    }




