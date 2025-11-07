package com.newton.inventory_request.controllers;

import com.kylypso.annotations.HasRole;
import com.kylypso.dto.AuthUser;
import com.kylypso.enums.Role;
import com.newton.inventory_request.dto.MineRequestResponse;
import com.newton.inventory_request.dto.RequestResponse;
import com.newton.inventory_request.dto.SaveRequest;
import com.newton.inventory_request.services.RequestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/inventory-request")
public class RequestController {

    private final RequestService requestService;

    @GetMapping
    public Page<RequestResponse> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return requestService.getAll(page, size);
    }

    @HasRole(except = Role.PURCHASING)
    @GetMapping("/mine")
    public Page<MineRequestResponse> getMine(
            AuthUser user,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return requestService.getAllFromCurrentUser(user.id(), page, size);
    }

    @HasRole(except = Role.PURCHASING)
    @PostMapping
    public void save(
            AuthUser user,
            @Valid @RequestBody SaveRequest saveRequest
    ) {
        requestService.save(user, saveRequest);
    }

    @HasRole(except = Role.INVENTORY)
    @PatchMapping("/update-status/{id}")
    public void updateStatus(
            @PathVariable Long id,
            @RequestParam String status
    ) {
        requestService.updateStatus(id, status);
    }

    @HasRole(except = Role.PURCHASING)
    @PatchMapping("/cancel-status/{id}")
    public void cancelStatus(
            @PathVariable Long id
    ) {
        requestService.cancelStatus(id);
    }

}
