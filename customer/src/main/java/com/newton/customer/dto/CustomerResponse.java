package com.newton.customer.dto;

import lombok.Builder;

@Builder
public record CustomerResponse(
        Long id,
        String name,
        String email,
        String phoneNumber,
        String address
) {
}
