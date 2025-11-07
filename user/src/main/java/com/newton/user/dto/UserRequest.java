package com.newton.user.dto;

import com.newton.user.rules.allowed_rules.AllowedRoles;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserRequest {

    @NotEmpty
    private String name;

    @NotEmpty
    private String username;

    @NotEmpty
    private String password;

    @AllowedRoles(values = {"ADMIN", "SALES", "PRODUCTION", "INVENTORY", "PURCHASING"})
    private String role;

}
