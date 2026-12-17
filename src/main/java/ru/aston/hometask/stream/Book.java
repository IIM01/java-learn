package ru.aston.hometask.stream;

public record Book(
        String title,
        String author,
        int pages,
        int year,
        String genre,
        String isbn
) {
}