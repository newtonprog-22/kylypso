package com.newton.production_request.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "order", path = "/api/v1/order/details")
public interface OrderDetailsClient {

    @PostMapping("/update-as-out-of-stock/{id}")
    void updateAsOutOfStock(@PathVariable Long id);

}
