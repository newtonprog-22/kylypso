package com.newton.product.dto;

import lombok.Builder;

@Builder
public record ProductResponse(
        Long id,
        String name,
        String description,
        String brand,
        String wholeSalePrice,
        String marketPrice,
        Long parentId
) {
}
