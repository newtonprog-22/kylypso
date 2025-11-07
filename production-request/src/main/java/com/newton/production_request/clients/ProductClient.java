package com.newton.production_request.clients;

import com.newton.production_request.dto.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@FeignClient(name = "product", path = "/api/v1/product")
public interface ProductClient {

    @PostMapping("/find-by-ids")
    List<Product> findByIds(@RequestBody List<Long> ids);

    @GetMapping("/{id}")
    Optional<Product> findById(@PathVariable Long id);

}
