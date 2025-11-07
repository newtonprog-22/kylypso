package com.newton.user.dto;

import lombok.Builder;

@Builder
public record UserResponse(
        Long id,
        String name,
        String username,
        String role
) {
}
