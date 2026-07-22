package com.ecommerce.prices.domain.port.in;

import com.ecommerce.prices.domain.model.Price;

import java.time.LocalDateTime;

public interface GetApplicablePriceUseCase {

    /**
     * Finds the price to apply for a product of a brand at a given date.
     */
    Price execute(Long brandId, Long productId, LocalDateTime applicationDate);
}