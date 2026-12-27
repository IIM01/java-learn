package ru.aston.hometask.patterns.proxy;

public record Book(
        String title,
        String author,
        int pages,
        int year,
        String genre,
        String isbn
) {
}