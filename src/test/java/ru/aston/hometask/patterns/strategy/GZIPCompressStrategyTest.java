package ru.aston.hometask.patterns.strategy;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import java.util.zip.GZIPInputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GZIPCompressStrategyTest {

    private static final File OUTPUT = new File("output.gz");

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
    void shouldCreateGzipFile() {
        new GZIPCompressStrategy().compress();
        assertTrue(OUTPUT.exists(), "Архив output.gz должен быть создан");
        assertTrue(OUTPUT.length() > 0, "Архив не должен быть пустым");
    }

    @Test
    void shouldContainExpectedContentAfterDecompression() throws Exception {
        new GZIPCompressStrategy().compress();

        try (GZIPInputStream gis = new GZIPInputStream(new FileInputStream(OUTPUT))) {
            String content = new String(gis.readAllBytes(), StandardCharsets.UTF_8);
            assertEquals("Text content", content, "Содержимое после распаковки должно совпадать");
        }
    }
}