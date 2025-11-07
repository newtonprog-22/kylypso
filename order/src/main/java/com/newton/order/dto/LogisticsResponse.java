package com.newton.order.dto;

import lombok.Builder;

@Builder
public record LogisticsResponse(
        Long id,
        User sales,
        Customer customer,
        Product product,
        String qty,
        String um,
        String status,
        String address,
        String remarks
) {
}
