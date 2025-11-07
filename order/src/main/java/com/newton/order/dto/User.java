package com.newton.order.dto;

public record User(
        Long id,
        String name,
        String username,
        String role
) {
}
