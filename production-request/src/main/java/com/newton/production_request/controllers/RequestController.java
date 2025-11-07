package com.newton.production_request.controllers;

import com.kylypso.annotations.HasRole;
import com.kylypso.dto.AuthUser;
import com.kylypso.enums.Role;
import com.newton.production_request.dto.ForDispatchRequest;
import com.newton.production_request.dto.MineRequestResponse;
import com.newton.production_request.dto.RequestResponse;
import com.newton.production_request.dto.SaveRequest;
import com.newton.production_request.services.RequestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/production-request")
public class RequestController {

    private final RequestService requestService;

    @GetMapping
    public Page<RequestResponse> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return requestService.getAll(page, size);
    }

    @HasRole(except = Role.INVENTORY)
    @GetMapping("/mine")
    public Page<MineRequestResponse> getMine(
            AuthUser user,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return requestService.getAllFromCurrentUser(user.id(), page, size);
    }

    @HasRole(except = Role.INVENTORY)
    @PostMapping
    public void save(
            AuthUser user,
            @Valid @RequestBody SaveRequest saveRequest
    ) {
        requestService.save(user, saveRequest);
    }

    @HasRole(except = Role.PRODUCTION)
    @PostMapping("/update-as-dispatch")
    public void updateAsDispatch(
            @Valid @RequestBody ForDispatchRequest request
    ) {
        requestService.updateAsDispatch(request);
    }

    @HasRole(except = Role.PRODUCTION)
    @PatchMapping("/update-as-out-of-stock/{id}")
    public void updateAsOutOfStock(
            @PathVariable Long id
    ) {
        requestService.updateAsOutOfStock(id);
    }

    @HasRole(except = Role.PRODUCTION)
    @PatchMapping("/update-status/{id}")
    public void updateStatus(
            @PathVariable Long id,
            @RequestParam String status
    ) {
        requestService.updateStatus(id, status);
    }

    @HasRole(except = Role.INVENTORY)
    @PatchMapping("/cancel-status/{id}")
    public void cancelStatus(
            @PathVariable Long id
    ) {
        requestService.cancelStatus(id);
    }

}
