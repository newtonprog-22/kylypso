package com.newton.user.mappers;

import com.newton.user.dto.FullUserResponse;
import com.newton.user.dto.UserRequest;
import com.newton.user.dto.UserResponse;
import com.newton.user.entities.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse toUserResponse(User user);
    User fromUserRequest(UserRequest userRequest);
    FullUserResponse toFullUserResponse(User user);

}
