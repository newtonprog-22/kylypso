package com.newton.user.rules.allowed_rules;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class Validator implements ConstraintValidator<AllowedRoles, String> {

    private Set<String> allowedValues;

    @Override
    public void initialize(AllowedRoles constraintAnnotation) {
        allowedValues = Arrays.stream(constraintAnnotation.values())
                .collect(Collectors.toSet());
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) return false;

        return allowedValues.contains(value);
    }
}