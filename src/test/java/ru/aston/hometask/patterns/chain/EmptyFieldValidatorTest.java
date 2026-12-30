package ru.aston.hometask.patterns.chain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class EmptyFieldValidatorTest {

    private final EmptyFieldValidator validator = new EmptyFieldValidator();

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t", "\n"})
    void shouldFailWhenEmailIsBlank(String badEmail) {
        ValidationResult result = validator.check(badEmail);

        assertFalse(result.isSuccess());
        assertEquals("Поле не должно быть пустым", result.getMessage());
    }

    @Test
    void shouldPassWhenEmailIsNotBlank() {
        ValidationResult result = validator.check("user@example.com");

        assertTrue(result.isSuccess());
    }
}