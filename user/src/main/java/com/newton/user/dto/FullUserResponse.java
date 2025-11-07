package com.newton.user.dto;

import lombok.Builder;

@Builder
public record FullUserResponse (
        Long id,
        String name,
        String username,
        String password,
        String role
) {
}
