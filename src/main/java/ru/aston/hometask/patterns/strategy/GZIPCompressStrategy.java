package ru.aston.hometask.patterns.strategy;

import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.zip.GZIPOutputStream;

public class GZIPCompressStrategy implements Compressable {
    private static final String OUTPUT = "output.gz";
    private static final String CONTENT = "Text content";

    public void compress() {
        try(GZIPOutputStream gos = new GZIPOutputStream(new FileOutputStream(OUTPUT))){
            byte[] buffer = CONTENT.getBytes(StandardCharsets.UTF_8);
            gos.write(buffer);
        } catch (Exception e) {
            throw new RuntimeException("Не удалось создать архив", e);
        }
    }
}
