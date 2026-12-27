package ru.aston.hometask.patterns.decorator;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class DecoratorCombinationTest {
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
    void shouldSumPricesRegardlessOfOrder() {
        VideoTariff first = new NoAdsDecorator(new FullHdDecorator(new BaseVideoTariff()));
        VideoTariff second = new FullHdDecorator(new NoAdsDecorator(new BaseVideoTariff()));
        assertEquals(250, first.getPrice());
        assertEquals(250, second.getPrice());
    }

    @Test
    void shouldCombineCharacteristicsRegardlessOfOrder() {
        VideoTariff first = new NoAdsDecorator(new FullHdDecorator(new BaseVideoTariff()));
        VideoTariff second = new FullHdDecorator(new NoAdsDecorator(new BaseVideoTariff()));
        assertEquals("1080p", first.getQuality());
        assertEquals("1080p", second.getQuality());
        assertEquals(0, first.getAdDurationSeconds());
        assertEquals(0, second.getAdDurationSeconds());
    }

    @Test
    void shouldPlay1080pWithoutAdsWhenBothApplied() {
        VideoTariff tariff = new NoAdsDecorator(new FullHdDecorator(new BaseVideoTariff()));
        tariff.playVideo();
        String output = out.toString();
        assertTrue(output.contains("1080p"));
        assertFalse(output.contains("без рекламы"));
    }

    @Test
    void shouldContainBothOptionsInDescription() {
        VideoTariff tariff = new NoAdsDecorator(new FullHdDecorator(new BaseVideoTariff()));
        String description = tariff.getDescription();
        assertTrue(description.contains("1080p"));
        assertTrue(description.contains("без рекламы"));
    }
}