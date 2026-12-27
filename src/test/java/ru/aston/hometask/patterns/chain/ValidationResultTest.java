package ru.aston.hometask.patterns.chain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidationResultTest {

    @Test
    void shouldCreateSuccessResult() {
        ValidationResult result = ValidationResult.success();

        assertTrue(result.isSuccess());
        assertNull(result.getMessage());
    }

    @Test
    void shouldCreateFailureResult() {
        ValidationResult result = ValidationResult.failure("ошибка");

        assertFalse(result.isSuccess());
        assertEquals("ошибка", result.getMessage());
    }
}