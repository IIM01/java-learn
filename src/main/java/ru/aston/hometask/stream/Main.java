package ru.aston.hometask.stream;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Student> students = new StudentsReader().read();
        new StudentsProcessor().process(students);
    }
}