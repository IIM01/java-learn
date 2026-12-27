package ru.aston.hometask.patterns.decorator;

public class Main {
    public static void main(String[] args) {
        VideoTariff base = new BaseVideoTariff();
        VideoTariff noAds = new NoAdsDecorator(base);
        VideoTariff fullHd = new FullHdDecorator(base);
        VideoTariff both = new NoAdsDecorator(new FullHdDecorator(base));
        VideoTariff bothReversed = new FullHdDecorator(new NoAdsDecorator(base));

        System.out.println("=== Base ===");
        System.out.println(base.getDescription() + " | " + base.getPrice());
        base.playVideo();

        System.out.println("\n=== NoAds ===");
        System.out.println(noAds.getDescription() + " | " + noAds.getPrice());
        noAds.playVideo();

        System.out.println("\n=== FullHd ===");
        System.out.println(fullHd.getDescription() + " | " + fullHd.getPrice());
        fullHd.playVideo();

        System.out.println("\n=== Both (NoAds -> FullHd -> Base) ===");
        System.out.println(both.getDescription() + " | " + both.getPrice());
        both.playVideo();

        System.out.println("\n=== Both reversed (FullHd -> NoAds -> Base) ===");
        System.out.println(bothReversed.getDescription() + " | " + bothReversed.getPrice());
        bothReversed.playVideo();
    }
}
