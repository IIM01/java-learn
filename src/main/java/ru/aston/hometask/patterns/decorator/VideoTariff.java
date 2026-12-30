package ru.aston.hometask.patterns.decorator;

public interface VideoTariff {
    int getPrice();
    int getAdDurationSeconds();
    String getQuality();
    String getDescription();
    default void playVideo() {
        if (getAdDurationSeconds() > 0) {
            System.out.println("Показ рекламы " + getAdDurationSeconds() + " сек...");
        }
        System.out.println("Воспроизведение в " + getQuality());
    }
}