package com.ecommerce.prices.application;

import com.ecommerce.prices.domain.exception.PriceNotFoundException;
import com.ecommerce.prices.domain.model.Price;
import com.ecommerce.prices.domain.port.out.PriceRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;

class GetApplicablePriceServiceTest {

    private static final Long BRAND_ID = 1L;
    private static final Long PRODUCT_ID = 35455L;
    private static final LocalDateTime QUERY_DATE = LocalDateTime.of(2020, 6, 14, 16, 0);

    private static final Price BASE_PRICE = price(1L, 0, "35.50");
    private static final Price PROMO_PRICE = price(2L, 1, "25.45");

    private final PriceRepository repository = mock(PriceRepository.class);
    private final GetApplicablePriceService service = new GetApplicablePriceService(repository);

    @Test
    void returns_highest_priority_price_when_several_overlap() {
        given(repository.findCandidates(BRAND_ID, PRODUCT_ID, QUERY_DATE)).willReturn(List.of(BASE_PRICE, PROMO_PRICE));

        Price result = service.execute(BRAND_ID, PRODUCT_ID, QUERY_DATE);

        assertThat(result).isEqualTo(PROMO_PRICE);
    }

    @Test
    void returns_single_candidate_when_only_one_applies() {
        given(repository.findCandidates(BRAND_ID, PRODUCT_ID, QUERY_DATE)).willReturn(List.of(BASE_PRICE));

        Price result = service.execute(BRAND_ID, PRODUCT_ID, QUERY_DATE);

        assertThat(result).isEqualTo(BASE_PRICE);
    }

    @Test
    void throws_when_no_candidate_found() {
        given(repository.findCandidates(BRAND_ID, PRODUCT_ID, QUERY_DATE)).willReturn(List.of());

        assertThatThrownBy(() -> service.execute(BRAND_ID, PRODUCT_ID, QUERY_DATE)).isInstanceOf(PriceNotFoundException.class);
    }

    private static Price price(Long priceList, int priority, String amount) {
        return new Price(BRAND_ID, PRODUCT_ID, priceList, LocalDateTime.of(2020, 6, 14, 0, 0), LocalDateTime.of(2020, 12, 31, 23, 59, 59), priority, new BigDecimal(amount), "EUR");
    }
}