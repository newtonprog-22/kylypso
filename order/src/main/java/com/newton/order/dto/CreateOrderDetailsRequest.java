package com.newton.order.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateOrderDetailsRequest {
    @NotNull
    private Long productId;
    private String requestedPrice;
    @NotNull
    private String qty;
    @NotNull
    private String um;
}
