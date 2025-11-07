package com.newton.inventory_request.clients;

import com.newton.inventory_request.dto.Requester;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "user", path = "/api/v1/user-internal")
public interface RequesterClient {

    @PostMapping("/find-by-ids")
    List<Requester> findByIds(@RequestBody List<Long> ids);

}
