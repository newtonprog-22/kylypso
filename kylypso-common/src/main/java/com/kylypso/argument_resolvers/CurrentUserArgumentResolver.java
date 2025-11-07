package com.kylypso.argument_resolvers;

import com.kylypso.dto.AuthUser;
import com.kylypso.enums.Role;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;
import org.springframework.web.server.ResponseStatusException;

@Component
public class CurrentUserArgumentResolver implements HandlerMethodArgumentResolver {

    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return parameter.getParameterType().equals(AuthUser.class);
    }

    @Override
    public Object resolveArgument(MethodParameter parameter, ModelAndViewContainer mavContainer,
                                  NativeWebRequest webRequest, WebDataBinderFactory binderFactory) {
        String userIdHeader = webRequest.getHeader("X-User-Id");
        String userRole = webRequest.getHeader("X-User-Role");
        if (userIdHeader ==null || userRole == null)
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Missing Headers");

        Role currentRole;
        try {
            currentRole = Role.valueOf(userRole.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Invalid Role");
        }

        try {
            Long userId = Long.parseLong(userIdHeader);
            return new AuthUser(userId, currentRole);
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid User ID format");
        }
    }
}