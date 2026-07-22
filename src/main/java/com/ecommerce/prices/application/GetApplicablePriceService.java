package com.ecommerce.prices.application;

import com.ecommerce.prices.domain.exception.PriceNotFoundException;
import com.ecommerce.prices.domain.model.Price;
import com.ecommerce.prices.domain.port.in.GetApplicablePriceUseCase;
import com.ecommerce.prices.domain.port.out.PriceRepository;

import java.time.LocalDateTime;
import java.util.Comparator;

public class GetApplicablePriceService implements GetApplicablePriceUseCase {

    private final PriceRepository priceRepository;

    public GetApplicablePriceService(PriceRepository priceRepository) {
        this.priceRepository = priceRepository;
    }

    @Override
    public Price execute(Long brandId, Long productId, LocalDateTime applicationDate) {
        return priceRepository.findCandidates(brandId, productId, applicationDate).stream()
                .max(Comparator.comparingInt(Price::priority))
                .orElseThrow(() -> new PriceNotFoundException(brandId, productId, applicationDate));
    }
}