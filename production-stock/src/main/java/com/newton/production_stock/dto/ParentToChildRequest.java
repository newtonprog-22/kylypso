package com.newton.production_stock.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParentToChildRequest {

    @NotNull
    private Long parentId;
    @NotNull
    private List<Child> children;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Child {
        private Long id;
        private String qty;
        private String um;
    }

}
