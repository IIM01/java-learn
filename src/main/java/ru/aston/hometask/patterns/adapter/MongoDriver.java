package ru.aston.hometask.patterns.adapter;

public class MongoDriver {
    public void openConnection(String connectionString) {
        System.out.println("Mongo: opening connection -> " + connectionString);
    }

    public void runCommand(String jsonCommand) {
        System.out.println("Mongo: running command -> " + jsonCommand);
    }

    public void close() {
        System.out.println("Mongo: closed");
    }
}