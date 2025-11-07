package com.newton.order.controllers;

import com.newton.order.dto.ForDeliverRequest;
import com.newton.order.dto.OrderDetailsResponse;
import com.newton.order.dto.UpdateDetailsStatusRequest;
import com.newton.order.services.OrderDetailsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/order/details")
public class OrderDetailsController {

    private final OrderDetailsService orderDetailsService;

    @PatchMapping("/update-status/{id}")
    public void updateDetailsStatus(@PathVariable Long id, @Valid @RequestBody UpdateDetailsStatusRequest request){
        orderDetailsService.updateStatus(id, request);
    }

    @PostMapping("/update-as-for-deliver")
    public void updateAsForDeliver(@Valid @RequestBody ForDeliverRequest request){
        orderDetailsService.updateAsForDeliver(request);
    }

    @PostMapping("/update-as-out-of-stock/{id}")
    public void updateAsOutOfStock(@PathVariable Long id){
        orderDetailsService.updateAsOutOfStock(id);
    }

    @GetMapping("/get-by-order-id/{orderId}")
    public List<OrderDetailsResponse> getByOrderId(@PathVariable Long orderId){
        return orderDetailsService.getByOrderId(orderId);
    }

}
