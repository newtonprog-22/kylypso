package com.newton.user.controllers;

import com.newton.user.dto.UserRequest;
import com.newton.user.dto.UserResponse;
import com.newton.user.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user-admin")
public class AdminUserController {

    private final UserService userService;

    @GetMapping
    public Page<UserResponse> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return userService.getAllUsers(page, size);
    }

    @GetMapping("/get-by-role/{role}")
    public List<UserResponse> getByRole(@PathVariable String role) {
        return userService.getByRole(role);
    }

    @GetMapping("/{id}")
    public Optional<UserResponse> findById(@PathVariable Long id) {
        return userService.findById(id);
    }

    @PostMapping
    public void save(@Valid @RequestBody UserRequest userRequest) {
        userService.save(userRequest);
    }

    @PutMapping("/{id}")
    public void save(@PathVariable Long id, @Valid @RequestBody UserRequest userRequest) {
        userService.update(id, userRequest);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }

}
