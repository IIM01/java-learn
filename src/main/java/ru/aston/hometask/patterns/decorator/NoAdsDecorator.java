package ru.aston.hometask.patterns.decorator;

public class NoAdsDecorator extends VideoTariffDecorator{
    private static final int SURCHARGE = 100;

    public NoAdsDecorator(VideoTariff wrapped) {
        super(wrapped);
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " + без рекламы";
    }

    @Override
    public int getPrice() {
        return wrapped.getPrice() + SURCHARGE;
    }

    @Override
    public int getAdDurationSeconds() {
        return 0;
    }
}
