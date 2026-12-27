package ru.aston.hometask.patterns.chain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class ChainTest {

    private AbstractValidator chain;

    @BeforeEach
    void setUp() {
        AbstractValidator empty = new EmptyFieldValidator();
        AbstractValidator length = new LengthValidator();
        AbstractValidator regex = new RegexValidator();

        empty.setNext(length);
        length.setNext(regex);
        chain = empty;
    }

    @Test
    void shouldPassWholeChainForValidEmail() {
        ValidationResult result = chain.validate("user@example.com");

        assertTrue(result.isSuccess());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t", "\n"})
    void shouldStopAtEmptyFieldValidator(String badEmail) {
        ValidationResult result = chain.validate(badEmail);

        assertFalse(result.isSuccess());
        assertEquals("Поле не должно быть пустым", result.getMessage());
    }

    @Test
    void shouldStopAtLengthValidatorForShortEmail() {
        ValidationResult result = chain.validate("a@b.");

        assertFalse(result.isSuccess());
        assertTrue(result.getMessage().contains("от 5 до 254"));
    }

    @Test
    void shouldStopAtLengthValidatorForLongEmail() {
        String tooLong = "a".repeat(249) + "@b.com";

        ValidationResult result = chain.validate(tooLong);

        assertFalse(result.isSuccess());
        assertTrue(result.getMessage().contains("от 5 до 254"));
    }

    @Test
    void shouldStopAtRegexValidatorForMalformedEmail() {
        ValidationResult result = chain.validate("not-an-email");

        assertFalse(result.isSuccess());
        assertEquals("Некорректный формат email", result.getMessage());
    }
}