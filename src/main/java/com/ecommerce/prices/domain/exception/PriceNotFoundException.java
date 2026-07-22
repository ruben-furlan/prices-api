package com.ecommerce.prices.domain.exception;

import java.time.LocalDateTime;

public class PriceNotFoundException extends RuntimeException {

    private static final String PRICE_NOT_FOUND = "No price found for brand %d, product %d at %s";

    /**
     * Resolves the applicable price by selecting the highest-priority candidate.
     *
     * @throws PriceNotFoundException if no price applies at the given date
     */
    public PriceNotFoundException(Long brandId, Long productId, LocalDateTime applicationDate) {
        super(PRICE_NOT_FOUND.formatted(brandId, productId, applicationDate));
    }
}