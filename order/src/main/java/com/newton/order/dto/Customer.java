package com.newton.order.dto;

import lombok.Builder;

@Builder
public record Customer(
        Long id,
        String name,
        String address
) {
}
