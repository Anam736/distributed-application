package com.example.demo.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import com.example.demo.model.Currency;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.annotation.Value;



/**
 * Service class to handle price-related operations.
 * This class provides utilities to perform precise calculations and rounding for product prices.
 */
@Service
public class PriceCalculationService {
    @Value("${app.discount.percentage:10}")
    private int voucherDiscountPercentage;
    @Value("${app.currency.default:EURO}")
    private String defaultCurrency;


    // Hardcoded voucher discount percentage (can be made configurable later)
//    private static final int VOUCHER_DISCOUNT_PERCENTAGE = 10;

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
    /**
     * Converts an amount from one currency to another using hardcoded conversion rates.
     *
     * @param amount       The amount to convert.
     * @param fromCurrency The original currency.
     * @param toCurrency   The target currency.
     * @return The converted amount rounded to 2 decimal places.
     */
    public BigDecimal convertCurrency(BigDecimal amount, Currency fromCurrency, Currency toCurrency) {
        if (fromCurrency == toCurrency) {
            return roundPrice(amount); // No conversion needed
        }

        BigDecimal conversionRate;

        if (fromCurrency == Currency.EURO && toCurrency == Currency.DOLLAR) {
            conversionRate = BigDecimal.valueOf(1.1); // 1 EUR = 1.1 USD
        } else if (fromCurrency == Currency.DOLLAR && toCurrency == Currency.EURO) {
            conversionRate = BigDecimal.valueOf(0.91); // 1 USD = 0.91 EUR
        } else {
            throw new IllegalArgumentException("Unsupported currency conversion");
        }

        return roundPrice(amount.multiply(conversionRate)); // Apply conversion rate and round
    }
    /**
     * Applies a percentage voucher discount to a given price.
     * The discount percentage is hardcoded but will be made configurable later.
     *
     * @param price The original price before discount.
     * @return The discounted price rounded to 2 decimal places.
     */
    public BigDecimal applyVoucher(BigDecimal price) {
        if (price == null) {
            throw new IllegalArgumentException("Price cannot be null");
        }

        BigDecimal discountMultiplier = BigDecimal.valueOf(1 - (voucherDiscountPercentage / 100.0));
        BigDecimal discountedPrice = price.multiply(discountMultiplier);

        return roundPrice(discountedPrice); // Round the final discounted price
    }
    public int getVoucherDiscountPercentage() {
        return voucherDiscountPercentage;
    }
    public String getDefaultCurrency() {
        return defaultCurrency;
    }
    public BigDecimal convertTotalPrice(BigDecimal amount, Currency targetCurrency) {
        return convertCurrency(amount, Currency.valueOf(defaultCurrency), targetCurrency);
    }



}
