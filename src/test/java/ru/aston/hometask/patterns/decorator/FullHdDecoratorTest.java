package ru.aston.hometask.patterns.decorator;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class FullHdDecoratorTest {
    private final FullHdDecorator decorator = new FullHdDecorator(new BaseVideoTariff());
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
        assertEquals(150, decorator.getPrice());
    }

    @Test
    void shouldReturn1080pQuality() {
        assertEquals("1080p", decorator.getQuality());
    }

    @Test
    void shouldKeepWrappedAdDuration() {
        assertEquals(15, decorator.getAdDurationSeconds());
    }

    @Test
    void shouldAppend1080pToDescription() {
        assertTrue(decorator.getDescription().contains("1080p"));
    }

    @Test
    void shouldPrint1080pWhenPlaying() {
        decorator.playVideo();
        String output = out.toString();
        assertTrue(output.contains("1080p"));
        assertTrue(output.contains("Показ рекламы"));
    }
}