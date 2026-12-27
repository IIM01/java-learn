package ru.aston.hometask.patterns.chain;

public class EmptyFieldValidator extends AbstractValidator {
    @Override
    protected ValidationResult check(String email) {
        if (email == null || email.trim().isEmpty()) {
            return ValidationResult.failure("Поле не должно быть пустым");
        }
        return ValidationResult.success();
    }
}