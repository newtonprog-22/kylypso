package com.newton.user.services;

import com.newton.user.dto.FullUserResponse;
import com.newton.user.dto.UserRequest;
import com.newton.user.dto.UserResponse;
import com.newton.user.entities.User;
import com.newton.user.mappers.UserMapper;
import com.newton.user.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true)
    public Page<UserResponse> getAllUsers(int page, int size) {
        Page<User> users = userRepository.findAll(PageRequest.of(page, size));
        return users.map(userMapper::toUserResponse);
    }

    @Transactional(readOnly = true)
    public List<UserResponse> findByIds(List<Long> ids) {
        return userRepository
                .findByIds(ids)
                .stream()
                .map(userMapper::toUserResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public Optional<UserResponse> findById(Long id) {
        return userRepository
                .findById(id)
                .map(userMapper::toUserResponse);
    }

    @Transactional(readOnly = true)
    public List<UserResponse> getByRole(String role) {
        return userRepository.findByRole(role)
                .stream()
                .map(userMapper::toUserResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public Optional<FullUserResponse> findByUsername(String username) {
        return userRepository
                .findByUsername(username)
                .map(userMapper::toFullUserResponse);
    }

    @Transactional
    public void save(UserRequest userRequest) {
        if (userRepository.findByUsername(userRequest.getUsername()).isPresent()) {
            throw  new RuntimeException("Username already exists");
        }
        User user = userMapper.fromUserRequest(userRequest);
        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        userRepository.save(user);
    }

    @Transactional
    public void update(Long id, UserRequest userRequest) {
        Optional<User> user = userRepository.findByUsername(userRequest.getUsername());
        if (user.isPresent() && !Objects.equals(user.get().getId(), id)) {
            throw  new RuntimeException("Username already exists");
        }

        User userToUpdate = userMapper.fromUserRequest(userRequest);
        userToUpdate.setId(id);
        userToUpdate.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        userRepository.save(userToUpdate);
    }

    @Transactional
    public void delete(Long id) {
        userRepository.deleteById(id);
    }
}
