package ru.aston.hometask.patterns.proxy;

import java.util.List;
import java.util.Objects;

public record Student(
        int id,
        String firstName,
        String lastName,
        String faculty,
        String group,
        List<Book> books
) {
    public Student {
        books = List.copyOf(Objects.requireNonNull(books, "У студента нет списка книг"));
    }

    @Override
    public String toString() {
        return "Студент: " + firstName + " " + lastName
                + " (факультет: " + faculty + ", группа: " + group + ")";
    }
}