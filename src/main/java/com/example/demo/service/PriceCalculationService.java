package com.example.demo.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PriceCalculationService {
    /**
            * Rounds a given price to 2 decimal places, rounding up from 0.5.
            *
            * @param price The price to be rounded.
            * @return The rounded price as BigDecimal .
     */
    public BigDecimal roundPrice(BigDecimal price) {
        if (price == null) {
            throw new IllegalArgumentException("Price cannot be null");
        }
        return price.setScale(2, RoundingMode.HALF_UP); // Rounds up from 0.5
    }
}
