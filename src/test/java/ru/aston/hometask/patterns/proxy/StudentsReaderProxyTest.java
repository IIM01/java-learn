package ru.aston.hometask.patterns.proxy;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StudentsReaderProxyTest {

    @Test
    void shouldReturnNotEmptyListOnFirstRead() {
        Readable<Student> proxy = new StudentsReaderProxy();

        List<Student> students = proxy.read();

        assertNotNull(students);
        assertFalse(students.isEmpty());
        assertTrue(students.stream().allMatch(student -> student != null));
    }

    @Test
    void shouldReturnSameInstanceOnSecondRead() {
        Readable<Student> proxy = new StudentsReaderProxy();

        List<Student> firstRead = proxy.read();
        List<Student> secondRead = proxy.read();

        assertSame(firstRead, secondRead);
    }
}