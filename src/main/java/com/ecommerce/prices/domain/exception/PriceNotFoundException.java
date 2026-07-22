package com.ecommerce.prices.domain.exception;

import java.time.LocalDateTime;

public class PriceNotFoundException extends RuntimeException {

    /**
     * Resolves the applicable price by selecting the highest-priority candidate.
     *
     * @throws PriceNotFoundException if no price applies at the given date
     */
    public PriceNotFoundException(Long brandId, Long productId, LocalDateTime applicationDate) {
        super("No price found for brand %d, product %d at %s".formatted(brandId, productId, applicationDate));
    }
}