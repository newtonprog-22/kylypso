package com.newton.auth.repositories;

import com.newton.auth.entities.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByTokenAndIpAddressAndUserAgent(String token, String ipAddress, String userAgent);
    Optional<RefreshToken> findByUserIdAndIpAddressAndUserAgent(Long userId, String ipAddress, String userAgent);

    @Modifying
    void deleteByTokenAndIpAddressAndUserAgent(String token, String ipAddress, String userAgent);

}
