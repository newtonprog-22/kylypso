package com.newton.user.services;

import com.newton.user.dto.FullUserResponse;
import com.newton.user.dto.UserRequest;
import com.newton.user.dto.UserResponse;
import com.newton.user.entities.User;
import com.newton.user.mappers.UserMapper;
import com.newton.user.repositories.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTests {

    @Mock
    private UserRepository userRepository;
    @Mock
    private UserMapper userMapper;
    @Mock
    private PasswordEncoder passwordEncoder;
    @InjectMocks
    private UserService userService;

    @Test
    void shouldGetAllUsers() {
        User user = User.builder()
                .id(1L)
                .name("admin")
                .username("admin")
                .role("ADMIN")
                .build();
        Page<User> page = new PageImpl<>(
                List.of(user),
                PageRequest.of(0, 10),
                1                      // total elements
        );
        when(userMapper.toUserResponse(any())).thenReturn(UserResponse.builder()
                .name("admin")
                .username("admin")
                .role("ADMIN")
                .build()
        );
        when(userRepository.findAll(PageRequest.of(0, 10))).thenReturn(page);

        assertThat(userService.getAllUsers(0, 10))
                .hasSize(1)
                .first()
                .extracting(UserResponse::username, UserResponse::name)
                .containsExactly("admin", "admin");

        verify(userRepository, times(1)).findAll(any(PageRequest.class));
        verify(userMapper, times(1)).toUserResponse(any());
    }

    @Test
    void shouldFindUserByUsername() {
        when(userRepository.findByUsername("admin")).thenReturn(Optional.of(
                User.builder()
                        .name("admin")
                        .username("admin")
                        .password("password")
                        .role("ADMIN")
                        .build()
        ));
        when(userMapper.toFullUserResponse(any())).thenReturn(FullUserResponse.builder()
                .id(1L)
                .name("admin")
                .username("admin")
                .password("password")
                .role("ADMIN")
                .build()
        );

        assertThat(userService.findByUsername("admin"))
                .isPresent()
                .get()
                .extracting(FullUserResponse::username, FullUserResponse::name)
                .containsExactly("admin", "admin");

        verify(userRepository).findByUsername("admin");
        verify(userMapper).toFullUserResponse(any());
    }

    @Test
    void shouldSaveUser() {
        User user = User.builder()
                .name("admin")
                .username("admin")
                .password("password")
                .role("ADMIN")
                .build();
        when(userRepository.save(any())).thenReturn(user);
        when(userMapper.fromUserRequest(any())).thenReturn(user);
        when(passwordEncoder.encode(anyString())).thenReturn("encoded-password");

        userService.save(UserRequest.builder()
                .name("admin")
                .username("admin")
                .password("password")
                .role("ADMIN")
                .build()
        );

        verify(userRepository, times(1)).save(any());
        verify(userMapper, times(1)).fromUserRequest(any());
        verify(passwordEncoder).encode(anyString());
    }

    @Test
    void shouldUpdateUser() {
        User user = User.builder()
                .id(1L)
                .name("admin")
                .username("admin")
                .password("password")
                .role("ADMIN")
                .build();
        when(userRepository.save(any())).thenReturn(user);
        when(userRepository.findByUsername("admin")).thenReturn(Optional.of(user));
        when(userMapper.fromUserRequest(any())).thenReturn(user);
        when(passwordEncoder.encode(anyString())).thenReturn("encoded-password");

        userService.update(1L, UserRequest.builder()
                .name("admin")
                .username("admin")
                .password("password")
                .role("ADMIN")
                .build()
        );

        verify(userRepository, times(1)).findByUsername("admin");
        verify(userRepository, times(1)).save(any());
        verify(userMapper, times(1)).fromUserRequest(any());
        verify(passwordEncoder).encode(anyString());
    }


}
