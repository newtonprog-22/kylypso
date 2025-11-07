package com.newton.auth.controllers;

import com.newton.auth.dto.LoginRequest;
import com.newton.auth.dto.LoginResponse;
import com.newton.auth.dto.RegisterRequest;
import com.newton.auth.services.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public void register(@Valid @RequestBody RegisterRequest registerRequest){
        authService.register(registerRequest);
    }

    @PostMapping("/login")
    public LoginResponse login(
            @Valid @RequestBody LoginRequest loginRequest,
            HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse
    ){
        return authService.login(loginRequest, httpServletRequest,  httpServletResponse);
    }

    @PostMapping("/logout")
    public void logout(
            HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse
    ){
        authService.logout(httpServletRequest,  httpServletResponse);
    }

    @PostMapping("/refresh")
    public LoginResponse refresh(
//            @Valid @RequestBody RefreshRequest refreshRequest,
            HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse
    ){
        return authService.refresh(
//                refreshRequest.getRefreshToken(),
                httpServletRequest,
                httpServletResponse
        );
    }

}
