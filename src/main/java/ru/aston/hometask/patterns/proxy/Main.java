package ru.aston.hometask.patterns.proxy;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Readable<Student> studentsReaderProxy = new StudentsReaderProxy();
        long start = System.nanoTime();
        List<Student> firstRead = studentsReaderProxy.read();
        double elapsedMillis = (System.nanoTime() - start) / 1_000_000.0;
        System.out.println("Миллисекунд, затраченных на первое чтение: " + elapsedMillis);

        start = System.nanoTime();
        List<Student> secondRead = studentsReaderProxy.read();
        elapsedMillis = (System.nanoTime() - start) / 1_000_000.0;
        System.out.println("Миллисекунд, затраченных на второе чтение: " + elapsedMillis);

        System.out.println("Размеры двух полученных списков равны: " + (firstRead == secondRead));

        new StudentsProcessor().process(secondRead);
    }
}