package ru.aston.hometask.patterns.strategy;

import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class ZIPCompressStrategy implements Compressable{
    private static final String FILE = "text.txt";
    private static final String OUTPUT = "output.zip";
    private static final String CONTENT = "Text content";

    public void compress() {
        try(ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(OUTPUT))) {
            zos.putNextEntry(new ZipEntry(FILE));
            byte[] buffer = CONTENT.getBytes(StandardCharsets.UTF_8);
            zos.write(buffer);
            zos.closeEntry();
        } catch (Exception e) {
            throw new RuntimeException("Не удалось создать архив", e);
        }
    }
}
