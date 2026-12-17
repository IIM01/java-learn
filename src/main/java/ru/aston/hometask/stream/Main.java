package ru.aston.hometask.stream;

import tools.jackson.databind.ObjectMapper;

import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        ObjectMapper mapper = new ObjectMapper();
        StudentsWrapper wrapper = mapper.readValue(
                Path.of("src/main/resources/students.json"),
                StudentsWrapper.class
        );
        List<Student> students = wrapper.students();
        students.stream()
                .peek(System.out::println)
                .map(Student::books)
                .flatMap(List::stream)
                .sorted(Comparator.comparingInt(Book::pages))
                .distinct()
                .filter(book -> book.year() > 2000)
                .limit(3)
                .map(Book::year)
                .findFirst()
                .ifPresentOrElse(
                        year -> System.out.println("Полученный год книги: " + year),
                        () -> System.out.println("Книга отсутствует")
                );
    }
}
