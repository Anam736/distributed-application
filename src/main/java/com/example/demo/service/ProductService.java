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
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public static final List<product> products = new ArrayList<>();

    // Constructor to add some initial products (Optional)
//    public ProductService() {
//        products.add(new product(1L, "T-Shirt", 19.99, "M", "Red"));
//        products.add(new product(2L, "Jeans", 49.99, "L", "Blue"));
//        products.add(new product(3L, "Jacket", 89.99, "S", "Black"));
//        products.add(new product(4L, "Sneakers", 59.99, "42", "White"));
//        products.add(new product(5L, "Hat", 14.99, "One Size", "Green"));
//    }

    // Get all products
    //public List<product> getAllProducts() {
        //return products;
    //}
    public List<product> getAllProducts() {
        //System.out.println("Fetching all products: " + products);
       // return products; // Make sure this list is not null or empty
//        System.out.println("Fetched products: " + products);

        return productRepository.findAll();


    }


    // Get a product by ID
    public product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);

//        Optional<product> product = products.stream()
//                .filter(p -> p.getId().equals(id))
//                .findFirst();
//        return product.orElse(null); // Return null if not found
    }

    // Add a new product (checking for duplicates)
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


    // Filter products by color and name
    public List<product> getFilteredProducts(String color, String name) {
        return null;

        /*
        if (color == null && name == null) {
            return productRepository.findAll(); // Return all products if no filter is applied
        }
        if (color != null && name != null) {
           // return productRepository.findByColorAndName(color, name);
        } else if (color != null) {
            return productRepository.findByColor(color); // Add this method in the repository
        } else {
            return productRepository.findByName(name); // Add this method in the repository
        }*/
    }

    public List<product> getProductsByColor(String color) {
        return productRepository.findByColor(color);
    }

    // Get black products
    public List<product> getGreenProducts() {
        return productRepository.findByColor("Green");
    }

    public List<product> getTShirts() {
        return productRepository.findByName("T-Shirt");
    }
    public List<product> getBlackProducts() {
        return productRepository.findByColor("Black");
    }
    public List<product> getProductsByName(String name) {
        return productRepository.findByNameIgnoreCase(name);

    }


    // Get green products


    // Get T-Shirts

    public List<product> deleteProductById(Long id) {

            productRepository.deleteById(id);
            return productRepository.findAll(); // Return the updated list of products


    }

    public Page<product> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable); // Pagination is handled here
    }
//        Optional<product> product = products.stream()
//                .filter(p -> p.getId().equals(id))
//                .findFirst();
//
//        if (product.isPresent()) {
//            products.remove(product.get());
//            return products;  // Return the updated list of products after deletion
//        } else {
//            return null;  // Return null if the product is not found
//        }

    public product updateProduct(product updatedProduct) {
//        Optional<product> existingProduct = products.stream()
//                .filter(p -> p.getId().equals(updatedProduct.getId()))
//                .findFirst();
//
//        if (existingProduct.isPresent()) {
//            product p = existingProduct.get();
//            p.setName(updatedProduct.getName());
//            p.setColor(updatedProduct.getColor());
//            p.setPrice(updatedProduct.getPrice());
//            p.setSize(updatedProduct.getSize());
//            return p; // Return the updated product
//        } else {
//            return null; // Return null if the product with given ID is not found
//        }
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
