package ru.aston.hometask.immutable;

public class Main {
    public static void main(String[] args) {
        Address address = new Address("Челябинск");
        Order order = new Order(address);

        System.out.println("После создания");
        System.out.println("Оригинальный: " + address);
        System.out.println("Внутри Order: " + order);
        System.out.println();

        // Меняем оригинальный мутабельный класс
        address.setCity("Екатеринбург");
        System.out.println("После изменения оригинального мутабельного класса");
        System.out.println("Оригинальный: " + address);
        System.out.println("Внутри Order: " + order);
        System.out.println("Города у оригинала и внутри Order одинаковые: " + order.equals(new Order(address)));
        System.out.println();

        // Пытаемся изменить мутабельный класс внутри иммутабельного
        Address leakedAddress = order.getAddress();
        leakedAddress.setCity("Орёл");
        System.out.println("После попытки изменения внутреннего мутабельного класса");
        System.out.println("Внутри Order: " + order);
        System.out.println("Города у утекшего адреса и внутри Order одинаковые: " + order.equals(new Order(leakedAddress)));
    }
}