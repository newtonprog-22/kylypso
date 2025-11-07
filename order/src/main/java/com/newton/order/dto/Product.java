package com.newton.order.dto;

import lombok.Builder;

@Builder
public record Product(
        Long id,
        String name,
        String description,
        String brand
) {
}
