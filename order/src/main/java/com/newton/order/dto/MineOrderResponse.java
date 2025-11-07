package com.newton.order.dto;

import lombok.Builder;

import java.time.LocalDate;

@Builder
public record MineOrderResponse(
        Long id,
        Customer customer,
        String address,
        LocalDate date,
        String status
) {
}
