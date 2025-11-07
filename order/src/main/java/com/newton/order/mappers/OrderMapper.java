package com.newton.order.mappers;

import com.newton.order.dto.*;
import com.newton.order.entities.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.LocalDate;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    default Order toOrder(CreateOrderRequest request, Long salesId) {
        if (request == null) return null;

        return Order.builder()
                .salesId(salesId)
                .customerId(request.getCustomerId())
                .address(request.getAddress())
                .date(LocalDate.now())
                .build();
    }

    default OrderResponse toOrderResponse(Order order, User user, Customer customer) {
        if (order == null) return null;

        return OrderResponse.builder()
                .id(order.getId())
                .sales(user)
                .customer(customer)
                .address(order.getAddress())
                .date(order.getDate())
                .status(order.getStatus())
                .build();
    }

    @Mapping(target = "customer", source = "customer")
    @Mapping(target = "id", source = "order.id")
    @Mapping(target = "address", source = "order.address")
    @Mapping(target = "date", source = "order.date")
    @Mapping(target = "status", source = "order.status")
    MineOrderResponse toMineOrderResponse(Order order, Customer customer);

}
