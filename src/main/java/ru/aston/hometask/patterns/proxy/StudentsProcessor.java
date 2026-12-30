package ru.aston.hometask.patterns.proxy;

import java.util.List;

public class StudentsProcessor {
    public void process(List<Student> students) {
        students.stream()
                .peek(System.out::println)
                .map(Student::books)
                .flatMap(List::stream)
                .forEach(System.out::println);
    }
}