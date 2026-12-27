package ru.aston.hometask.patterns.adapter;

public class Main {
    public static void main(String[] args) {
        runScenario(new PostgresAdapter());
        System.out.println("---");
        runScenario(new MongoAdapter());
    }

    private static void runScenario(Database database) {
        database.connect();
        database.executeQuery("SELECT * FROM users");
        database.disconnect();
    }
}