package com.newton.order.clients;

import com.newton.order.dto.ProductionRequestSaveRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "production-request", path = "/api/v1/production-request")
public interface ProductionRequestClient {

    @PostMapping
    void save(ProductionRequestSaveRequest request);

}
