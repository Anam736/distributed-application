package com.example.demo.service;

import com.example.demo.dto.ProductDetailDTO;
import com.example.demo.model.product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductDetailFacade {

    @Autowired
    private ProductService productService;

    @Autowired
    private InventoryService inventoryService;

    /**
     * Get the ProductDetailDTO by combining product and stock information.
     *
     * @param productId the ID of the product
     * @return ProductDetailDTO containing product, stock, and sold-out status
     */
    public ProductDetailDTO getProductDetail(Long productId) {
        // Fetch product details from ProductService
        product product = productService.getProductById(productId);

        // Fetch stock information from InventoryService
        int stock = inventoryService.getStockForProductId(productId, (int) (Math.random() * 10) + 5);
        boolean isSoldOut = stock == 0;

        return new ProductDetailDTO(product, stock, isSoldOut);
    }
}
