package ru.aston.hometask.patterns.strategy;

import java.util.Objects;

public class Archiver {
    private Compressable strategy;

    public Archiver(Compressable strategy) {
        this.strategy = Objects.requireNonNull(strategy, "Стратегия не должна быть null");
    }

    public void setStrategy(Compressable strategy) {
        this.strategy = Objects.requireNonNull(strategy, "Стратегия не должна быть null");
    }
    public void compress() {
        strategy.compress();
    }
}
