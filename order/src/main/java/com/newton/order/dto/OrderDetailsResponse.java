package com.newton.order.dto;

import lombok.Builder;

@Builder
public record OrderDetailsResponse(
    Long id,
    Product product,
    String requestedPrice,
    String qty,
    String um,
    String status,
    String remarks
){}
