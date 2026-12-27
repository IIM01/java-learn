package ru.aston.hometask.patterns.decorator;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class BaseVideoTariffTest {
    private final BaseVideoTariff tariff = new BaseVideoTariff();
    private ByteArrayOutputStream out;
    private PrintStream originalOut;

    @BeforeEach
    void setUp() {
        originalOut = System.out;
        out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void shouldReturnZeroPrice() {
        assertEquals(0, tariff.getPrice());
    }

    @Test
    void shouldReturn720pQuality() {
        assertEquals("720p", tariff.getQuality());
    }

    @Test
    void shouldReturn15SecondsAdDuration() {
        assertEquals(15, tariff.getAdDurationSeconds());
    }

    @Test
    void shouldReturnBaseDescription() {
        assertEquals("Базовый тариф", tariff.getDescription());
    }

    @Test
    void shouldPrintAdAnd720pWhenPlaying() {
        tariff.playVideo();
        String output = out.toString();
        assertTrue(output.contains("Показ рекламы"));
        assertTrue(output.contains("720p"));
    }
}