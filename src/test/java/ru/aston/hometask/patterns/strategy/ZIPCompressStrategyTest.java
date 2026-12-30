package ru.aston.hometask.patterns.strategy;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ZIPCompressStrategyTest {

    private static final File OUTPUT = new File("output.zip");

    @BeforeEach
    void cleanBefore() {
        deleteOutput();
    }

    @AfterEach
    void cleanAfter() {
        deleteOutput();
    }

    private void deleteOutput() {
        if (OUTPUT.exists()) {
            OUTPUT.delete();
        }
    }

    @Test
    void shouldCreateZipFile() {
        new ZIPCompressStrategy().compress();
        assertTrue(OUTPUT.exists(), "Архив output.zip должен быть создан");
        assertTrue(OUTPUT.length() > 0, "Архив не должен быть пустым");
    }

    @Test
    void shouldContainTextEntryWithExpectedContent() throws Exception {
        new ZIPCompressStrategy().compress();

        try (ZipFile zipFile = new ZipFile(OUTPUT)) {
            ZipEntry entry = zipFile.getEntry("text.txt");
            assertNotNull(entry, "В архиве должна быть запись text.txt");

            try (InputStream is = zipFile.getInputStream(entry)) {
                String content = new String(is.readAllBytes(), StandardCharsets.UTF_8);
                assertEquals("Text content", content, "Содержимое записи должно совпадать");
            }
        }
    }
}