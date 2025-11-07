package com.newton.user.rules.allowed_rules;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = Validator.class)
@Target({ ElementType.FIELD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface AllowedRoles {
    String message() default "Role is not valid";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

    String[] values(); // list of allowed values
}
