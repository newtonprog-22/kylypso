package com.newton.auth.services;

import com.newton.auth.clients.UserClient;
import com.newton.auth.dto.CustomUserDetails;
import com.newton.auth.dto.UserResponse;
import com.newton.auth.exceptions.AuthenticationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserClient userClient;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserResponse user = userClient.findByUsername(username)
                .orElseThrow(() -> new AuthenticationException("Incorrect credentials"));

        return new CustomUserDetails(
                user.id(),
                user.username(),
                user.password(),
                user.role()
        );
    }
}
