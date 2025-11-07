package com.newton.production_request.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SaveRequest {

    private Long requesterId;
    private Long orderDetailsId;

    @NotNull
    private Long productId;
    @NotNull
    private String qty;
    @NotNull
    private String um;

}
