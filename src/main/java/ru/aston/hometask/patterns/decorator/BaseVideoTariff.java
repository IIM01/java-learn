package ru.aston.hometask.patterns.decorator;

public class BaseVideoTariff implements VideoTariff{
    @Override
    public String getDescription() {
        return "Базовый тариф";
    }
    @Override
    public int getPrice() {
        return 0;
    }

    @Override
    public int getAdDurationSeconds() {
        return 15;
    }

    @Override
    public String getQuality() {
        return "720p";
    }
}
