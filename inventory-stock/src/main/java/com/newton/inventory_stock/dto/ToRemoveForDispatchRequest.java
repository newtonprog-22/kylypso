package com.newton.inventory_stock.dto;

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
public class ToRemoveForDispatchRequest {

    private List<Stock> stocks;

    @Data
    @AllArgsConstructor
    public static class Stock{
        @NotNull
        private Long id;
        @NotNull
        private String qty;
    }

}
