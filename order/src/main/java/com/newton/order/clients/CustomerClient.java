package com.newton.order.clients;

import com.newton.order.dto.Customer;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@FeignClient(name = "customer", path = "/api/v1/customer")
public interface CustomerClient {

    @PostMapping("/find-by-ids")
    List<Customer> findByIds(@RequestBody List<Long> ids);

    @GetMapping("/{id}")
    Optional<Customer> findById(@PathVariable Long id);

}
