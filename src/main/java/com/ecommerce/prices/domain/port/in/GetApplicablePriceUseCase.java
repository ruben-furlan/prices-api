package com.ecommerce.prices.domain.port.in;

import com.ecommerce.prices.domain.model.Price;

import java.time.LocalDateTime;

public interface GetApplicablePriceUseCase {

    Price execute(Long brandId, Long productId, LocalDateTime applicationDate);
}