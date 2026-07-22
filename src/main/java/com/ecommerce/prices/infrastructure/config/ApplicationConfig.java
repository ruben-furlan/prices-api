package com.ecommerce.prices.infrastructure.config;

import com.ecommerce.prices.application.GetApplicablePriceService;
import com.ecommerce.prices.domain.port.in.GetApplicablePriceUseCase;
import com.ecommerce.prices.domain.port.out.PriceRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    GetApplicablePriceUseCase getApplicablePriceUseCase(PriceRepository priceRepository) {
        return new GetApplicablePriceService(priceRepository);
    }
}