package ru.aston.hometask.patterns.builder;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        User user = User.builder("User", "user@example.com")
                .about("about")
                .hobbies("some hobbies")
                .social(List.of("telegram", "vk"))
                .build();
    }
}
