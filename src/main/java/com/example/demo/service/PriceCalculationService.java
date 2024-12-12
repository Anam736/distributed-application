package com.example.demo.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import org.springframework.stereotype.Service;

/**
 * Service class to handle price-related operations.
 * This class provides utilities to perform precise calculations and rounding for product prices.
 */
@Service
public class PriceCalculationService {

    /**
     * Rounds a given price to 2 decimal places using HALF_UP rounding mode.
     * This method ensures consistent and precise pricing.
     *
     * Example:
     * If the input price is 19.995, the rounded value will be 20.00.
     * If the input price is 19.994, the rounded value will be 19.99.
     *
     * @param price The price to be rounded. Must be non-null.
     * @return The rounded price as a {@link BigDecimal}.
     * @throws IllegalArgumentException if the provided price is null.
     */
    public BigDecimal roundPrice(BigDecimal price) {
        if (price == null) {
            throw new IllegalArgumentException("Price cannot be null");
        }
        return price.setScale(2, RoundingMode.HALF_UP); // Rounds up from 0.5
    }
}
