package com.newton.production_stock.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SaveRequest {

    @NotNull
    private Long productId;
    @NotEmpty
    private String batchNo;
    @NotEmpty
    private String materialNo;
    @NotEmpty
    private String qty;
    @NotEmpty
    private String um;
    @NotNull
    private LocalDate expiryDate;

}
