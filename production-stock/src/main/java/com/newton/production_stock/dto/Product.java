package com.newton.production_stock.dto;

import lombok.Builder;

@Builder
public record Product(
        Long id,
        String name,
        String description,
        String brand,
        Long parentId
) {
}
