package com.newton.production_request.dto;

import lombok.Builder;

import java.time.LocalDate;

@Builder
public record RequestResponse(
        Long id,
        Requester requester,
        Product product,
        String qty,
        String um,
        String status,
        String remarks,
        LocalDate date
) {
}
