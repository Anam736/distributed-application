package com.example.demo.model;

import com.example.demo.service.PriceCalculationService;
import java.util.HashMap;
import java.util.Map;
import java.math.BigDecimal;

/**
 * Represents a shopping cart that stores products and their quantities,
 * calculates the total price, and allows products to be added.
 */
public class ShoppingCart {

    /**
     * A map to store products and their quantities.
     * The key is the product, and the value is the quantity.
     */
    public Map<product, Integer> products = new HashMap<>();

    /**
     * Service to handle price calculations, including rounding.
     */
    private final PriceCalculationService priceCalculationService;
    /**
     * Tracks if a voucher has been applied to the cart.
     */
    private boolean voucherApplied = false;

    /**
     * Stores the original total price before any discounts are applied.
     */
    private BigDecimal originalTotalPrice = BigDecimal.ZERO;
    private BigDecimal convertedTotalPrice = BigDecimal.ZERO;

    /**
     * Constructs a new shopping cart with a specified price calculation service.
     *
     * @param priceCalculationService the service used for price rounding and calculations
     */
    public ShoppingCart(PriceCalculationService priceCalculationService) {
        this.priceCalculationService = priceCalculationService;
    }

    /**
     * Calculates the total price of all items in the shopping cart.
     * The total is computed as the sum of (product price × quantity) for all products in the cart.
     * If a voucher is applied, the discount is reflected in the total.
     * @return the total price of the cart after rounding
     */
    public BigDecimal getTotalPrice() {
        if (convertedTotalPrice.compareTo(BigDecimal.ZERO) != 0) {
            return convertedTotalPrice; // Return converted price if exists
        }

        BigDecimal total = BigDecimal.ZERO;
        for (Map.Entry<product, Integer> entry : products.entrySet()) {
            BigDecimal productPrice = entry.getKey().getPrice();
            BigDecimal quantity = BigDecimal.valueOf(entry.getValue());
            total = total.add(productPrice.multiply(quantity));
        }

        originalTotalPrice = total;

        if (voucherApplied) {
            total = priceCalculationService.applyVoucher(total);
        }

        return priceCalculationService.roundPrice(total);
    }


    /**
     * Adds a product to the shopping cart.
     * If the product already exists in the cart, increments its quantity by 1.
     * Otherwise, adds the product with an initial quantity of 1.
     *
     * @param product the product to add to the cart
     */
    public void addProduct(product product) {
        if (products.containsKey(product)) {
            products.put(product, products.get(product) + 1); // Increment quantity if product exists
        } else {
            products.put(product, 1); // Add new product with quantity 1
        }
    }
    /**
     * Applies a voucher to the cart.
     */
    public void applyVoucher() {
        this.voucherApplied = true;
    }

    /**
     * Removes the voucher from the cart.
     */
    public void removeVoucher() {
        this.voucherApplied = false;
    }

    /**
     * Checks if a voucher is currently applied.
     *
     * @return true if a voucher is applied, false otherwise
     */
    public boolean isVoucherApplied() {
        return voucherApplied;
    }

    /**
     * Retrieves the original total price before any discounts were applied.
     *
     * @return the original total price
     */
    public BigDecimal getOriginalTotalPrice() {
        return originalTotalPrice;
    }
    public BigDecimal getConvertedTotalPrice() {
        return convertedTotalPrice.compareTo(BigDecimal.ZERO) == 0 ? getTotalPrice() : convertedTotalPrice;
    }

    public void setConvertedTotalPrice(BigDecimal price) {
        this.convertedTotalPrice = price;
    }
    private Currency currentCurrency = Currency.EURO; // Default to EUR

    public Currency getCurrentCurrency() {
        return currentCurrency;
    }

    public void setCurrentCurrency(Currency currency) {
        this.currentCurrency = currency;
    }

}
