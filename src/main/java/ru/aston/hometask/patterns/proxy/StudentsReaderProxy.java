package ru.aston.hometask.patterns.proxy;

import java.util.List;

public class StudentsReaderProxy implements Readable<Student> {
    private final Readable<Student> studentsReader = new StudentsReader();
    private List<Student> studentsCache = null;

    public List<Student> read() {
        if(studentsCache == null) {
            studentsCache = studentsReader.read();
        }
        return studentsCache;
    }
}
