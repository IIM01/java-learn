package ru.aston.hometask.patterns.strategy;

import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;

public class NoCompressStrategy implements Compressable {
    private static final String OUTPUT = "text.txt";
    private static final String CONTENT = "Text content";

    public void compress() {
        try (FileOutputStream fos = new FileOutputStream(OUTPUT)) {
            fos.write(CONTENT.getBytes(StandardCharsets.UTF_8));
        } catch (Exception e) {
            throw new RuntimeException("Не удалось записать файл", e);
        }
    }
}
