package com.newton.production_stock.dto;

import lombok.Builder;

import java.time.LocalDate;

@Builder
public record StockResponse(
        Long id,
        Product product,
        String batchNo,
        String materialNo,
        String qty,
        String um,
        LocalDate expiryDate
) {
}
