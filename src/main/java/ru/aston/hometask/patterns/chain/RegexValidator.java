package ru.aston.hometask.patterns.chain;

import java.util.regex.Pattern;

public class RegexValidator extends AbstractValidator {
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    @Override
    protected ValidationResult check(String email) {
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            return ValidationResult.failure("Некорректный формат email");
        }
        return ValidationResult.success();
    }
}