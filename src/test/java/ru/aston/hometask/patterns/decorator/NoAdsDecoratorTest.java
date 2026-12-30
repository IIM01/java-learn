package ru.aston.hometask.patterns.decorator;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class NoAdsDecoratorTest {
    private final NoAdsDecorator decorator = new NoAdsDecorator(new BaseVideoTariff());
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
    void shouldAddSurchargeToPrice() {
        assertEquals(100, decorator.getPrice());
    }

    @Test
    void shouldReturnZeroAdDuration() {
        assertEquals(0, decorator.getAdDurationSeconds());
    }

    @Test
    void shouldKeepWrappedQuality() {
        assertEquals("720p", decorator.getQuality());
    }

    @Test
    void shouldAppendNoAdsToDescription() {
        assertTrue(decorator.getDescription().contains("без рекламы"));
    }

    @Test
    void shouldNotPrintAdWhenPlaying() {
        decorator.playVideo();
        String output = out.toString();
        assertFalse(output.contains("без рекламы"));
        assertTrue(output.contains("720p"));
    }
}