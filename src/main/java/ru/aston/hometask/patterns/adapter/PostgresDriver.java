package ru.aston.hometask.patterns.adapter;

public class PostgresDriver {
    public void connect(String url, String user, String password) {
        System.out.println("Postgres: connecting to " + url + " as " + user);
    }

    public void executeSQL(String sql) {
        System.out.println("Postgres: executing SQL -> " + sql);
    }

    public void disconnect() {
        System.out.println("Postgres: disconnected");
    }
}