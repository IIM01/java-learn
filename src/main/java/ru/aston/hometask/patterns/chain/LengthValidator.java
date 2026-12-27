package ru.aston.hometask.patterns.chain;

public class LengthValidator extends AbstractValidator {
    private static final int MIN_LENGTH = 5;
    private static final int MAX_LENGTH = 254;

    @Override
    protected ValidationResult check(String email) {
        if (email.length() < MIN_LENGTH || email.length() > MAX_LENGTH) {
            return ValidationResult.failure(
                    "Длина email должна быть от " + MIN_LENGTH + " до " + MAX_LENGTH + " символов");
        }
        return ValidationResult.success();
    }
}