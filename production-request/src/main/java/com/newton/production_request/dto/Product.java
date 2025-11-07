package com.newton.production_request.dto;

import lombok.Builder;

@Builder
public record Product(
        Long id,
        String name,
        String description,
        String brand
) {
}
