package com.ecommerce.prices.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface PriceJpaRepository extends JpaRepository<PriceEntity, Long> {

    @Query("""
            select p from PriceEntity p
            where p.brandId = :brandId
              and p.productId = :productId
              and :date between p.startDate and p.endDate
            """)
    List<PriceEntity> findCandidates(@Param("brandId") Long brandId, @Param("productId") Long productId, @Param("date") LocalDateTime date);
}