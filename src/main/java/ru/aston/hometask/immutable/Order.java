package ru.aston.hometask.immutable;

import java.util.Objects;

public final class Order {
    private final Address address;

    public Order(Address address) {
        Objects.requireNonNull(address, "address must not be null");
        this.address = new Address(address);
    }

    public Address getAddress() {
        return new Address(this.address);
    }

    @Override
    public String toString() {
        return address.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return Objects.equals(address, order.address);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(address);
    }
}
