package ru.aston.hometask.patterns.chain;

import java.util.Objects;

public abstract class AbstractValidator {
    private AbstractValidator next;

    public void setNext(AbstractValidator next) {
        this.next = Objects.requireNonNull(next, "next не должен быть null");
    }

    public ValidationResult validate(String email) {
        ValidationResult result = check(email);
        if (!result.isSuccess()) {
            return result;
        }
        return next != null ? next.validate(email) : ValidationResult.success();
    }

    protected abstract ValidationResult check(String email);
}