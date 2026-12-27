package ru.aston.hometask.patterns.decorator;

public class FullHdDecorator extends VideoTariffDecorator {
    private static final int SURCHARGE = 150;

    public FullHdDecorator(VideoTariff wrapped) {
        super(wrapped);
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " + 1080p";
    }

    @Override
    public int getPrice() {
        return wrapped.getPrice() + SURCHARGE;
    }

    @Override
    public String getQuality() {
        return "1080p";
    }
}
