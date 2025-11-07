package com.newton.order.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateOrderRequest {

    private Long salesId;
    @NotNull
    private Long customerId;
    @NotEmpty
    private String address;
    @NotNull
    private List<CreateOrderDetailsRequest> details;

}
