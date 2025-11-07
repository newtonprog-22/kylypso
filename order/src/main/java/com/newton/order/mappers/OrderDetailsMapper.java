package com.newton.order.mappers;

import com.newton.order.dto.*;
import com.newton.order.entities.Order;
import com.newton.order.entities.OrderDetails;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderDetailsMapper {

    default OrderDetails toOrderDetails(CreateOrderDetailsRequest request, Order order) {
        if (request == null || order == null) return null;

        return OrderDetails.builder()
                .order(order)
                .productId(request.getProductId())
                .requestedPrice(request.getRequestedPrice())
                .qty(request.getQty())
                .um(request.getUm())
                .build();
    }

    default OrderDetailsResponse toOrderDetailsResponse(OrderDetails details, Product product) {
        if (details == null) return null;

        return OrderDetailsResponse.builder()
                .id(details.getId())
                .product(product)
                .requestedPrice(details.getRequestedPrice())
                .qty(details.getQty())
                .um(details.getUm())
                .status(details.getStatus())
                .remarks(details.getRemarks())
                .build();
    }

    default LogisticsResponse toLogisticsResponse(OrderDetails details, User sales, Customer customer, Product product, String address) {
        if (details == null) return null;

        return LogisticsResponse.builder()
                .id(details.getId())
                .product(product)
                .sales(sales)
                .customer(customer)
                .qty(details.getQty())
                .um(details.getUm())
                .address(address)
                .status(details.getStatus())
                .remarks(details.getRemarks())
                .build();
    }

}
