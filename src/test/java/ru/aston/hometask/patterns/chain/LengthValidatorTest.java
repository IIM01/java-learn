package ru.aston.hometask.patterns.chain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class LengthValidatorTest {

    private final LengthValidator validator = new LengthValidator();

    @Test
    void shouldPassWhenLengthIsAtMinimumBoundary() {
        ValidationResult result = validator.check("a@b.c");

        assertTrue(result.isSuccess());
    }

    @Test
    void shouldPassWhenLengthIsAtMaximumBoundary() {
        String email = "a".repeat(248) + "@b.com";

        ValidationResult result = validator.check(email);

        assertTrue(result.isSuccess());
    }

    @Test
    void shouldFailWhenLengthIsLessThanMinimum() {
        ValidationResult result = validator.check("a@b.");

        assertFalse(result.isSuccess());
        assertTrue(result.getMessage().contains("от 5 до 254"));
    }

    @Test
    void shouldFailWhenLengthIsGreaterThanMaximum() {
        String email = "a".repeat(249) + "@b.com";

        ValidationResult result = validator.check(email);

        assertFalse(result.isSuccess());
        assertTrue(result.getMessage().contains("от 5 до 254"));
    }
}