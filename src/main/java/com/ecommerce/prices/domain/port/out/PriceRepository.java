package com.ecommerce.prices.domain.port.out;

import com.ecommerce.prices.domain.model.Price;

import java.time.LocalDateTime;
import java.util.List;

public interface PriceRepository {

    /**
     * Returns all prices in force for the given brand and product at the given date.
     * Overlap resolution is not applied here; it belongs to the application layer.
     */
    List<Price> findCandidates(Long brandId, Long productId, LocalDateTime applicationDate);
}