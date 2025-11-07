package com.newton.auth.clients;

import com.newton.auth.dto.RegisterRequest;
import com.newton.auth.dto.UserResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Optional;

@FeignClient(name = "user", path = "/api/v1/user-internal")
public interface UserClient {

    @GetMapping("/find-by-username/{username}")
    Optional<UserResponse> findByUsername(@PathVariable String username);

    @GetMapping("/{id}")
    Optional<UserResponse> findById(@PathVariable Long id);

    @PostMapping
    void save(@RequestBody RegisterRequest registerRequest);

}
