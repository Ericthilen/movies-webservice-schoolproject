package com.eric.webbprojekt.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.util.StringUtils;

import java.util.Arrays;

public class MaxActorsCsvValidator implements ConstraintValidator<MaxActorsCsv, String> {
    private int max;

    @Override
    public void initialize(MaxActorsCsv constraintAnnotation) {
        this.max = constraintAnnotation.max();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (!StringUtils.hasText(value)) {
            return true;
        }

        String[] tokens = value.split(",", -1);
        if (tokens.length > max) {
            return false;
        }

        for (String token : tokens) {
            if (token.trim().isEmpty()) {
                return false;
            }
        }

        return true;
    }
}
