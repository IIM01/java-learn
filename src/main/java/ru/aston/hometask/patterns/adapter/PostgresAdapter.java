package ru.aston.hometask.patterns.adapter;

public class PostgresAdapter implements Database {
    private final PostgresDriver driver = new PostgresDriver();

    @Override
    public void connect() {
        driver.connect("jdbc:postgresql://localhost:5432/mydb", "admin", "secret");
    }

    @Override
    public void executeQuery(String query) {
        driver.executeSQL(query);
    }

    @Override
    public void disconnect() {
        driver.disconnect();
    }
}