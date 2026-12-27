package ru.aston.hometask.patterns.adapter;

public class MongoAdapter implements Database {
    private final MongoDriver driver = new MongoDriver();

    @Override
    public void connect() {
        driver.openConnection("mongodb://localhost:27017/mydb");
    }

    @Override
    public void executeQuery(String query) {
        driver.runCommand("{ \"command\": \"" + query + "\" }");
    }

    @Override
    public void disconnect() {
        driver.close();
    }
}