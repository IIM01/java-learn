package ru.aston.hometask.patterns.decorator;

public class VideoTariffDecorator implements VideoTariff {
    protected final VideoTariff wrapped;

    protected VideoTariffDecorator(VideoTariff wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription();
    }

    @Override
    public int getPrice() {
        return wrapped.getPrice();
    }

    @Override
    public int getAdDurationSeconds() {
        return wrapped.getAdDurationSeconds();
    }

    @Override
    public String getQuality() {
        return wrapped.getQuality();
    }
}
