package com.newton.user.controllers;

import com.newton.user.dto.FullUserResponse;
import com.newton.user.dto.UserRequest;
import com.newton.user.dto.UserResponse;
import com.newton.user.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user-internal")
public class InternalUserController {

    private final UserService userService;

    @GetMapping("/find-by-username/{username}")
    public Optional<FullUserResponse> findByUsername(@PathVariable String username) {
        return userService.findByUsername(username);
    }

    @GetMapping("/{id}")
    public Optional<UserResponse> findById(@PathVariable Long id) {
        return userService.findById(id);
    }

    @PostMapping("/find-by-ids")
    public List<UserResponse> findByIds(@RequestBody List<Long> ids) {
        return userService.findByIds(ids);
    }

    @PostMapping
    public void save(@Valid @RequestBody UserRequest userRequest) {
        userService.save(userRequest);
    }

}
