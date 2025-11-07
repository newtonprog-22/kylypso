package com.newton.production_request.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Table(name = "requests")
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Request {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long requesterId;
    private Long productId;
    private Long orderDetailsId;
    private String qty;
    private String um;
    @Builder.Default
    private String status = "PENDING";
    private String remarks;
    @Builder.Default
    private LocalDate date = LocalDate.now();

}
