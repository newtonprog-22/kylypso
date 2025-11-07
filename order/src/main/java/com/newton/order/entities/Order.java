package com.newton.order.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Table(name = "orders")
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long salesId;
    private Long customerId;
    private String address;
    private LocalDate date;

    @Builder.Default
    private String status = "PENDING";

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "order")
    private List<OrderDetails> orderDetails;

}
