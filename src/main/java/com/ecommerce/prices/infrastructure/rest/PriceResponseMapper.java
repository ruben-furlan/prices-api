package com.ecommerce.prices.infrastructure.rest;

import com.ecommerce.prices.domain.model.Price;
import com.ecommerce.prices.infrastructure.rest.dto.PriceResponse;
import org.springframework.stereotype.Component;

@Component
public class PriceResponseMapper {
    public PriceResponse toResponse(Price price) {
        return new PriceResponse()
                .productId(price.productId())
                .brandId(price.brandId())
                .priceList(price.priceList())
                .startDate(price.startDate())
                .endDate(price.endDate())
                .price(price.amount().doubleValue())
                .currency(price.currency());
    }
}
