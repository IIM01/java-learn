package ru.aston.hometask.immutable;

import java.util.Objects;

public class Address {
    private String city;

    public Address(String city) {
        this.city = city;
    }

    public Address(Address address) {
        Objects.requireNonNull(address, "address must not be null");
        this.city = address.city;
    }

    public String getCity() {
        return this.city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return "Address={city='" + this.city + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Address address = (Address) o;
        return Objects.equals(city, address.city);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(city);
    }
}
