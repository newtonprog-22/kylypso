package com.kylypso.annotations;


import com.kylypso.enums.Role;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.http.HttpStatus;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;

@Aspect
public class RoleValidationAspect {

    @Around("@annotation(hasRole)")
    public Object checkRole(ProceedingJoinPoint joinPoint, HasRole hasRole) throws Throwable {
        ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attrs == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No request context");
        }

        HttpServletRequest request = attrs.getRequest();
        String role = request.getHeader("X-User-Role");

        if (role == null) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Forbidden missing role");
        }

        Role currentRole;
        try {
            currentRole = Role.valueOf(role.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Forbidden: invalid role ");
        }

        if (hasRole.except().length > 0) {
            if (Arrays.asList(hasRole.except()).contains(currentRole))
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Forbidden: role must not be "+ Arrays.toString(hasRole.except()));
            return joinPoint.proceed();
        }

        if (hasRole.value().length > 0 && !Arrays.asList(hasRole.value()).contains(currentRole)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Forbidden: requires role " + Arrays.toString(hasRole.value()));
        }

        return joinPoint.proceed();
    }
}

