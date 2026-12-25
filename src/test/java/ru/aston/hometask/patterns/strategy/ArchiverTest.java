package ru.aston.hometask.patterns.strategy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ArchiverTest {

    @Test
    void shouldThrowWhenStrategyIsNullInConstructor() {
        assertThrows(NullPointerException.class, () -> new Archiver(null));
    }

    @Test
    void shouldThrowWhenStrategyIsNullInSetter() {
        Archiver archiver = new Archiver(new NoCompressStrategy());
        assertThrows(NullPointerException.class, () -> archiver.setStrategy(null));
    }

    @Test
    void shouldDelegateCompressCallToStrategy() {
        // Стратегия-заглушка: фиксирует, что её вызвали
        class SpyStrategy implements Compressable {
            boolean called = false;

            @Override
            public void compress() {
                called = true;
            }
        }

        SpyStrategy spy = new SpyStrategy();
        Archiver archiver = new Archiver(spy);
        archiver.compress();

        assertTrue(spy.called, "Archiver должен делегировать вызов стратегии");
    }

    @Test
    void shouldUseNewStrategyAfterSetter() {
        class SpyStrategy implements Compressable {
            boolean called = false;

            @Override
            public void compress() {
                called = true;
            }
        }

        SpyStrategy spy = new SpyStrategy();
        Archiver archiver = new Archiver(new NoCompressStrategy());
        archiver.setStrategy(spy);
        archiver.compress();

        assertTrue(spy.called, "Archiver должен использовать стратегию, установленную через сеттер");
    }
}