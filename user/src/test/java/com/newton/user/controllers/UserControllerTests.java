package com.newton.user.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.newton.user.dto.FullUserResponse;
import com.newton.user.dto.UserRequest;
import com.newton.user.dto.UserResponse;
import com.newton.user.entities.User;
import com.newton.user.repositories.UserRepository;
import com.newton.user.services.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
public class UserControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @Autowired
    private ObjectMapper objectMapper;
    @MockitoBean
    private UserRepository userRepository;

//    @Test
//    void shouldGetAllUsers() throws Exception {
//        UserResponse user = UserResponse.builder()
//                .id(1L)
//                .name("admin")
//                .username("admin")
//                .role("ADMIN")
//                .build();
//        Page<UserResponse> page = new PageImpl<>(
//                List.of(user),
//                PageRequest.of(0, 10), // page request (page = 0, size = 10)
//                1                      // total elements
//        );
//        when(userService.getAllUsers(0, 10)).thenReturn(page);
//
//        mockMvc.perform(get("/api/v1/user").accept(MediaType.APPLICATION_JSON))
//                .andExpect(status().isOk())
//                .andExpectAll(
//                        jsonPath("$.content[0].id").value(1),
//                        jsonPath("$.content[0].name").value("admin"),
//                        jsonPath("$.content[0].username").value("admin")
//                );
//    }
//
//    @Test
//    void shouldFindUserByUsername() throws Exception {
//        when(userService.findByUsername(anyString())).thenReturn(Optional.of(
//                FullUserResponse.builder()
//                        .id(1L)
//                        .name("admin")
//                        .username("admin")
//                        .role("ADMIN")
//                        .build()
//        ));
//
//        mockMvc.perform(get("/api/v1/user-internal/find-by-username").accept(MediaType.APPLICATION_JSON))
//                .andExpect(status().isOk())
//                .andExpectAll(
//                        jsonPath("$.id").value(1),
//                        jsonPath("$.name").value("admin"),
//                        jsonPath("$.username").value("admin")
//                );
//    }
//
//    @Test
//    void shouldSaveUser() throws Exception {
//        UserRequest userRequest = UserRequest.builder()
//                .name("admin")
//                .username("admin")
//                .password("password")
//                .role("ADMIN")
//                .build();
//
//        doNothing().when(userService).save(any());
//
//        mockMvc.perform(
//                        post("/api/v1/user")
//                                .contentType(MediaType.APPLICATION_JSON)
//                                .content(objectMapper.writeValueAsString(userRequest))
//                                .accept(MediaType.APPLICATION_JSON)
//                )
//                .andExpect(status().isOk());
//
//        verify(userService, times(1)).save(any());
//    }
//
//    @Test
//    void shouldUpdateUser() throws Exception {
//        UserRequest userRequest = UserRequest.builder()
//                .name("admin")
//                .username("admin")
//                .password("password")
//                .role("ADMIN")
//                .build();
//
//        doNothing().when(userService).update(eq(1L), any(UserRequest.class));
//
//        mockMvc.perform(
//                        put("/api/v1/user/1")
//                                .contentType(MediaType.APPLICATION_JSON)
//                                .content(objectMapper.writeValueAsString(userRequest))
//                                .accept(MediaType.APPLICATION_JSON)
//                )
//                .andExpect(status().isOk());
//
//        verify(userService).update(eq(1L), any(UserRequest.class));
//    }

}
