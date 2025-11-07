package com.newton.auth.dto;

import lombok.Builder;

@Builder
public record UserResponse(
        Long id,
        String name,
        String username,
        String password,
        String role
) {
}
