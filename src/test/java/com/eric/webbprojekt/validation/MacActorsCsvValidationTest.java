package com.eric.webbprojekt.validation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MaxActorsCsvValidatorTest {

    private final MaxActorsCsvValidator validator = new MaxActorsCsvValidator();

    @Test
    void isValid_shouldReturnTrueForNullOrEmpty() {
        validator.initialize(createAnnotation(4));
        assertTrue(validator.isValid(null, null));
        assertTrue(validator.isValid("", null));
        assertTrue(validator.isValid("  ", null));
    }

    @Test
    void isValid_shouldReturnTrueForValidCsv() {
        validator.initialize(createAnnotation(2));
        assertTrue(validator.isValid("Actor 1", null));
        assertTrue(validator.isValid("Actor 1, Actor 2", null));
    }

    @Test
    void isValid_shouldReturnFalseWhenExceedingMax() {
        validator.initialize(createAnnotation(2));
        assertFalse(validator.isValid("Actor 1, Actor 2, Actor 3", null));
    }

    @Test
    void isValid_shouldReturnFalseForEmptyTokens() {
        validator.initialize(createAnnotation(4));
        assertFalse(validator.isValid("Actor 1, , Actor 2", null));
        assertFalse(validator.isValid(",Actor 1", null));
        assertFalse(validator.isValid("Actor 1,", null));
    }

    private MaxActorsCsv createAnnotation(int max) {
        return new MaxActorsCsv() {
            @Override
            public String message() { return "max {max}"; }
            @Override
            public Class<?>[] groups() { return new Class[0]; }
            @Override
            public Class<? extends jakarta.validation.Payload>[] payload() { return new Class[0]; }
            @Override
            public int max() { return max; }
            @Override
            public Class<? extends java.lang.annotation.Annotation> annotationType() { return MaxActorsCsv.class; }
        };
    }
}
