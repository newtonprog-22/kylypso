package com.newton.user.controllers;

import com.newton.user.dto.UserRequest;
import com.newton.user.dto.UserResponse;
import com.newton.user.services.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user")
public class UserController {

    private final UserService userService;

    @GetMapping("/{id}")
    public Optional<UserResponse> findById(@PathVariable Long id, HttpServletRequest request) {
        verifyUser(id, request);
        return userService.findById(id);
    }

    @PutMapping("/{id}")
    public void save(@PathVariable Long id, @Valid @RequestBody UserRequest userRequest, HttpServletRequest request) {
        verifyUser(id, request);
        userService.update(id, userRequest);
    }

    private void verifyUser(Long id, HttpServletRequest request) {
        Long currentUserId;
        try {
            currentUserId = Long.parseLong(request.getHeader("X-User-Id"));
        } catch (Exception e) {
            throw new RuntimeException("User not found");
        }

        if (!currentUserId.equals(id))
            throw new RuntimeException("User not found");
    }

}
