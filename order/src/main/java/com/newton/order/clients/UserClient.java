package com.newton.order.clients;

import com.newton.order.dto.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@FeignClient(name = "user", path = "/api/v1/user-internal")
public interface UserClient {

    @PostMapping("/find-by-ids")
    List<User> findByIds(@RequestBody List<Long> ids);

    @GetMapping("/{id}")
    Optional<User> findById(@PathVariable Long id);

}
