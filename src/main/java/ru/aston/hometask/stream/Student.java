package ru.aston.hometask.stream;

import java.util.List;

public record Student(
        int id,
        String firstName,
        String lastName,
        String faculty,
        String group,
        List<Book> books
) {
    @Override
    public String toString() {
        return "Студент: " + firstName + " " + lastName
                + " (факультет: " + faculty + ", группа: " + group + ")";
    }
}