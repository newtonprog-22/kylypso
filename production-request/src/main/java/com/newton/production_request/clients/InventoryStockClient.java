package com.newton.production_request.clients;

import com.newton.production_request.dto.ForDispatchRequest;
import com.newton.production_request.dto.Requester;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@FeignClient(name = "inventory-stock", path = "/api/v1/inventory-stock")
public interface InventoryStockClient {

    @PostMapping("/remove-for-dispatch")
    void removeForDispatch(ForDispatchRequest request);

}
