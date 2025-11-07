package com.newton.order.controllers;

import com.kylypso.annotations.HasRole;
import com.kylypso.dto.AuthUser;
import com.kylypso.enums.Role;
import com.newton.order.dto.CreateOrderRequest;
import com.newton.order.dto.MineOrderResponse;
import com.newton.order.dto.OrderResponse;
import com.newton.order.dto.UpdateStatusRequest;
import com.newton.order.services.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/order")
public class OrderController {

    private final OrderService orderService;

    @HasRole(except = Role.SALES)
    @GetMapping
    public Page<OrderResponse> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return orderService.getAll(page, size);
    }

    @HasRole(value = Role.SALES)
    @GetMapping("/mine")
    public Page<MineOrderResponse> findAllMine(
            AuthUser authUser,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return orderService.getAllMine(authUser.id(), page, size);
    }

    @GetMapping("/{id}")
    public Optional<?> findById(
            AuthUser authUser, @PathVariable Long id
    ) {
        return orderService.findById(authUser, id);
    }

    @HasRole(except = Role.PRODUCTION)
    @PostMapping
    public void save(@Valid @RequestBody CreateOrderRequest createOrderRequest, AuthUser authUser) {
        orderService.save(authUser, createOrderRequest);
    }

    @HasRole(except = Role.SALES)
    @PatchMapping("/update-status/{id}")
    public void updateStatus(@PathVariable Long id, @Valid @RequestBody UpdateStatusRequest request){
        orderService.updateStatus(id, request.getStatus());
    }

    @HasRole(except = Role.PRODUCTION)
    @PatchMapping("/cancel-status/{id}")
    public void cancelStatus(@PathVariable Long id, AuthUser authUser){
        orderService.cancelStatus(id, authUser.id());
    }

}
