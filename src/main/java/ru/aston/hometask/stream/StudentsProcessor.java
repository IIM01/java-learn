package ru.aston.hometask.stream;

import java.util.Comparator;
import java.util.List;

public class StudentsProcessor {
    private final static int MIN_BOOK_YEAR = 2000;
    private final static int MAX_BOOKS = 3;

    public void process(List<Student> students) {
        students.stream()
                .peek(System.out::println)
                .map(Student::books)
                .flatMap(List::stream)
                .sorted(Comparator.comparingInt(Book::pages))
                .distinct()
                .filter(book -> book.year() > MIN_BOOK_YEAR)
                .limit(MAX_BOOKS)
                .map(Book::year)
                .findFirst()
                .ifPresentOrElse(
                        year -> System.out.println("Полученный год книги: " + year),
                        () -> System.out.println("Книга отсутствует")
                );
    }
}