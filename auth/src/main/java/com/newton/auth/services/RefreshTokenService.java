package com.newton.auth.services;

import com.newton.auth.entities.RefreshToken;
import com.newton.auth.exceptions.AuthenticationException;
import com.newton.auth.repositories.RefreshTokenRepository;
import com.newton.auth.utils.TokenUtils;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;

    public String save(Long userId, HttpServletRequest request) {
        String ipAddress = getClientIp(request);
        String userAgent = getUserAgent(request);

        RefreshToken refreshToken = refreshTokenRepository
                .findByUserIdAndIpAddressAndUserAgent(userId, ipAddress, userAgent)
                .orElseGet(() -> RefreshToken.builder()
                        .userId(userId)
                        .ipAddress(ipAddress)
                        .userAgent(userAgent)
                        .createdAt(LocalDateTime.now())
                        .build()
                );

        return saveToken(refreshToken);
    }

    public RefreshToken verifyToken(String token, HttpServletRequest request) {
        String ipAddress = getClientIp(request);
        String userAgent = getUserAgent(request);
        String hashedToken = TokenUtils.hashToken(token);
        RefreshToken refreshToken = refreshTokenRepository
                .findByTokenAndIpAddressAndUserAgent(hashedToken, ipAddress, userAgent)
                .orElseThrow(() -> new AuthenticationException("Invalid token"));

        if (refreshToken.getExpiresAt().isBefore(LocalDateTime.now())) {
            refreshTokenRepository.delete(refreshToken);
            throw new AuthenticationException("Token expired");
        }

        return refreshToken;
    }

    public void deleteToken(String token, HttpServletRequest request) {
        String ipAddress = getClientIp(request);
        String userAgent = getUserAgent(request);
        String hashedToken = TokenUtils.hashToken(token);
        refreshTokenRepository
                .deleteByTokenAndIpAddressAndUserAgent(hashedToken, ipAddress, userAgent);
    }

    public String update(RefreshToken refreshToken) {
        return saveToken(refreshToken);
    }

    private String saveToken(RefreshToken refreshToken) {
        String rawToken = TokenUtils.generateToken();
        String hashedToken = TokenUtils.hashToken(rawToken);

        refreshToken.setToken(hashedToken);
        refreshToken.setExpiresAt(LocalDateTime.now().plusDays(1));

        refreshTokenRepository.save(refreshToken);
        return rawToken;
    }

    private String getClientIp(HttpServletRequest request) {
        String ipAddress = request.getHeader("X-FORWARDED-FOR");
        return ipAddress != null ? ipAddress : request.getRemoteAddr();
    }

    private String getUserAgent(HttpServletRequest request) {
        return request.getHeader("USER-AGENT");
    }


    public void delete(Long id) {
        refreshTokenRepository.deleteById(id);
    }
}
