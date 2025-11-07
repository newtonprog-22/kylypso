package com.newton.production_request.dto;

import lombok.Builder;

@Builder
public record Requester(
        Long id,
        String name
) {
}
