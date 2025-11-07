package com.kylypso.dto;

import com.kylypso.enums.Role;

public record AuthUser(
        Long id,
        Role role
) {
}
