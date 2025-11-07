package com.newton.order.dto;

import com.newton.order.enums.DetailStatus;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UpdateDetailsStatusRequest {

    @NotNull
    private DetailStatus status;

    private String remarks;

    @NotNull
    private Long orderId;

}
