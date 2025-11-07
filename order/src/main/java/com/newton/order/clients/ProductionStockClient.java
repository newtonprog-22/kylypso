package com.newton.order.clients;

import com.newton.order.dto.ForDeliverRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "production-stock", path = "/api/v1/production-stock")
public interface ProductionStockClient {

    @PostMapping("/remove-for-deliver")
    void removeForDeliver(ForDeliverRequest request);

}
