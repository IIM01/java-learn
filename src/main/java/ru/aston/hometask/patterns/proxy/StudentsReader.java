package ru.aston.hometask.patterns.proxy;

import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.List;

public class StudentsReader implements Readable<Student> {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private static final String STUDENTS_FILE = "students.json";

    public List<Student> read() {
        InputStream is = getClass().getClassLoader().getResourceAsStream(STUDENTS_FILE);
        if (is == null) {
            throw new IllegalStateException("Файл не найден в classpath");
        }
        try (is) {
            Thread.sleep(3000); // имитируем медленную передачу данных
            StudentsWrapper wrapper = MAPPER.readValue(is, StudentsWrapper.class);
            return wrapper.students();
        } catch (Exception e) {
            throw new RuntimeException("Не удалось прочитать файл", e);
        }
    }
}