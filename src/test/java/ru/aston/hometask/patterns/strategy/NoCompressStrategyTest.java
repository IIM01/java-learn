package ru.aston.hometask.patterns.strategy;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NoCompressStrategyTest {

    private static final File OUTPUT = new File("text.txt");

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
    void shouldCreateOutputFileWithExpectedContent() throws Exception {
        new NoCompressStrategy().compress();

        assertTrue(OUTPUT.exists(), "Файл text.txt должен быть создан");
        String content = Files.readString(OUTPUT.toPath(), StandardCharsets.UTF_8);
        assertEquals("Text content", content, "Содержимое файла должно совпадать");
    }
}
