package com.ecommerce.prices.domain.port.out;

import com.ecommerce.prices.domain.model.Price;

import java.time.LocalDateTime;
import java.util.List;

public interface PriceRepository {

    List<Price> findCandidates(Long brandId, Long productId, LocalDateTime applicationDate);
}