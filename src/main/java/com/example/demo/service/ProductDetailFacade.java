package com.example.demo.service;

import com.example.demo.dto.ProductDetailDTO;
import com.example.demo.model.product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Facade service class to provide detailed product information.
 * This class combines product data and inventory details to create a comprehensive product view.
 */
@Service
public class ProductDetailFacade {

    /**
     * Service to manage product-related operations.
     */
    @Autowired
    private ProductService productService;

    /**
     * Service to manage inventory-related operations.
     */
    @Autowired
    private InventoryService inventoryService;

    /**
     * Retrieves the details of a specific product, including its stock level and sold-out status.
     *
     * @param productId The ID of the product to retrieve details for.
     * @return A {@link ProductDetailDTO} containing product information, stock levels, and sold-out status.
     */
    public ProductDetailDTO getProductDetail(Long productId) {
        // Fetch product details from ProductService
        product product = productService.getProductById(productId);

        // Fetch stock information from InventoryService
        int stock = inventoryService.getStockForProductId(productId, (int) (Math.random() * 10) + 5);
        boolean isSoldOut = stock == 0;

        // Create and return the ProductDetailDTO
        return new ProductDetailDTO(product, stock, isSoldOut);
    }
}
