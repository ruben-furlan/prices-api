package com.ecommerce.prices.infrastructure.rest;

import com.ecommerce.prices.domain.port.in.GetApplicablePriceUseCase;
import com.ecommerce.prices.infrastructure.rest.api.PricesApi;
import com.ecommerce.prices.infrastructure.rest.dto.PriceResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1")
public class PriceController implements PricesApi {

    private final GetApplicablePriceUseCase getApplicablePrice;
    private final PriceResponseMapper mapper;

    public PriceController(GetApplicablePriceUseCase getApplicablePrice, PriceResponseMapper mapper) {
        this.getApplicablePrice = getApplicablePrice;
        this.mapper = mapper;
    }

    @Override
    public ResponseEntity<PriceResponse> getApplicablePrice(LocalDateTime applicationDate, Long productId, Long brandId) {
        return ResponseEntity.ok(mapper.toResponse(getApplicablePrice.execute(brandId, productId, applicationDate)));
    }
}