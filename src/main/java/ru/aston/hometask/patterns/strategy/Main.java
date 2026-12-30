package ru.aston.hometask.patterns.strategy;

public class Main {
    public static void main(String[] args) {
        Archiver archiver = new Archiver(new ZIPCompressStrategy());
        archiver.compress();
        archiver.setStrategy(new GZIPCompressStrategy());
        archiver.compress();
        archiver.setStrategy(new NoCompressStrategy());
        archiver.compress();
    }
}
