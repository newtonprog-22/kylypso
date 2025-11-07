package com.newton.order.controllers;

import com.newton.order.dto.ForDeliverRequest;
import com.newton.order.dto.LogisticsResponse;
import com.newton.order.dto.OrderDetailsResponse;
import com.newton.order.dto.UpdateDetailsStatusRequest;
import com.newton.order.services.OrderDetailsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/logistics")
public class LogisticsController {

    private final OrderDetailsService orderDetailsService;

    @PatchMapping("/update-status/{id}")
    public void updateDetailsStatus(@PathVariable Long id, @Valid @RequestBody UpdateDetailsStatusRequest request){
        orderDetailsService.updateStatus(id, request);
    }

    @GetMapping
    public Page<LogisticsResponse> all(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ){
        return orderDetailsService.getAllForLogistics(page, size);
    }

}
