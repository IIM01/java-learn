package ru.aston.hometask.patterns.chain;

public class Main {
    public static void main(String[] args) {
        AbstractValidator emptyFieldValidator = new EmptyFieldValidator();
        AbstractValidator lengthValidator = new LengthValidator();
        AbstractValidator regexValidator = new RegexValidator();

        emptyFieldValidator.setNext(lengthValidator);
        lengthValidator.setNext(regexValidator);

        String email = "user@example.com";

        ValidationResult result = emptyFieldValidator.validate(email);

        if(!result.isSuccess()) System.out.println(result.getMessage());
    }
}
