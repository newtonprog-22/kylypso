package com.newton.production_request.dto;

import lombok.Builder;

import java.time.LocalDate;

@Builder
public record MineRequestResponse(
        Long id,
        Product product,
        String qty,
        String um,
        String status,
        String remarks,
        LocalDate date
) {
}
