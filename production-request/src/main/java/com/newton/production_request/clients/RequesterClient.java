package com.newton.production_request.clients;

import com.newton.production_request.dto.Requester;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@FeignClient(name = "user", path = "/api/v1/user-internal")
public interface RequesterClient {

    @PostMapping("/find-by-ids")
    List<Requester> findByIds(@RequestBody List<Long> ids);

    @GetMapping("/{id}")
    Optional<Requester> findById(@PathVariable Long id);

}
