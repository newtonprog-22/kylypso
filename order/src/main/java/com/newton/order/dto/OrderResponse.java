package com.newton.order.dto;

import lombok.Builder;

import java.time.LocalDate;

@Builder
public record OrderResponse(
        Long id,
        User sales,
        Customer customer,
        String address,
        LocalDate date,
        String status
) {
}
