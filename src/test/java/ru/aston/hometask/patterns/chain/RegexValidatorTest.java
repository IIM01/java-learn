package ru.aston.hometask.patterns.chain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class RegexValidatorTest {

    private final RegexValidator validator = new RegexValidator();

    @ParameterizedTest
    @ValueSource(strings = {
            "user@example.com",
            "first.last@example.co.uk",
            "user+tag@example.org",
            "user_name@example.com",
            "user-name@example.com",
            "a@b.cd"
    })
    void shouldPassWhenEmailMatchesRegex(String email) {
        assertTrue(validator.check(email).isSuccess());
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "not-an-email",
            "user@",
            "@example.com",
            "user@example",
            "user@.com",
            "user@example.c",
            "user example@example.com",
            "user@@example.com"
    })
    void shouldFailWhenEmailDoesNotMatchRegex(String badEmail) {
        ValidationResult result = validator.check(badEmail);

        assertFalse(result.isSuccess());
        assertEquals("Некорректный формат email", result.getMessage());
    }
}