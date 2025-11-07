package com.newton.order.dto;

import com.newton.order.entities.OrderDetails;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class DetailWOrder {

    private OrderDetails orderDetails;
    private Long salesId;
    private Long customerId;
    private String address;

}
