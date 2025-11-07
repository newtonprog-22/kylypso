package com.newton.auth.services;

import com.newton.auth.clients.UserClient;
import com.newton.auth.dto.*;
import com.newton.auth.entities.RefreshToken;
import com.newton.auth.exceptions.AuthenticationException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final RefreshTokenService refreshTokenService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserClient userClient;

    @Transactional
    public LoginResponse login(
            LoginRequest loginRequest,
            HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse
    ) {
        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                ));

        if (!authentication.isAuthenticated()) {
            throw new AuthenticationException("Incorrect credentials");
        }

        CustomUserDetails user = (CustomUserDetails) authentication.getPrincipal();

        String refreshToken = refreshTokenService.save(user.getUserId(), httpServletRequest);
        String accessToken = jwtService.generateToken(user.getUserId(), user.getUsername(), user.getRole());

        addRefreshTokenInResponse(refreshToken, httpServletResponse);

        return LoginResponse.builder()
                .accessToken(accessToken)
                .role(user.getRole())
                .build();
    }

    public void register(RegisterRequest registerRequest) {
        registerRequest.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        userClient.save(registerRequest);
    }

    @Transactional
    public LoginResponse refresh(
            HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse
    ) {
        String refreshToken = null;

        if (httpServletRequest.getCookies() != null) {
            for (Cookie cookie : httpServletRequest.getCookies()) {
                if ("refresh-token".equals(cookie.getName())) {
                    refreshToken = cookie.getValue();
                    break;
                }
            }
        }

        if (refreshToken == null) {
            throw new AuthenticationException("Refresh token is missing");
        }
        RefreshToken token = refreshTokenService.verifyToken(refreshToken, httpServletRequest);

        UserResponse user = userClient.findById(token.getUserId())
                .orElseThrow(() -> {
                    refreshTokenService.delete(token.getId());
                    return new AuthenticationException("Invalid token");
                });

        String newRefreshToken = refreshTokenService.update(token);
        String accessToken = jwtService.generateToken(
                user.id(),
                user.username(),
                user.role()
        );

        addRefreshTokenInResponse(newRefreshToken, httpServletResponse);

        return LoginResponse.builder()
                .accessToken(accessToken)
                .role(user.role())
                .build();
    }

    @Transactional
    public void logout(
            HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse
    ) {
        String refreshToken = null;

        if (httpServletRequest.getCookies() != null) {
            for (Cookie cookie : httpServletRequest.getCookies()) {
                if ("refresh-token".equals(cookie.getName())) {
                    refreshToken = cookie.getValue();
                    break;
                }
            }
        }

        if (refreshToken == null) return;

        refreshTokenService.deleteToken(refreshToken, httpServletRequest);

        ResponseCookie cookie = ResponseCookie.from("refresh-token", "1")
                .httpOnly(true)
                .secure(true)
                .sameSite("None")
                .maxAge(0)
                .path("/")
                .build();
        httpServletResponse.setHeader(HttpHeaders.SET_COOKIE, cookie.toString());
    }

    private void addRefreshTokenInResponse(String token, HttpServletResponse httpServletResponse) {
        ResponseCookie cookie = ResponseCookie.from("refresh-token", token)
                .httpOnly(true)
                .secure(true)
                .sameSite("None")
//                .sameSite("Strict")
                .maxAge(24 * 60 * 60)
                .path("/")
                .build();
        httpServletResponse.setHeader(HttpHeaders.SET_COOKIE, cookie.toString());
    }

}
