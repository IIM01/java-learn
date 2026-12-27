package ru.aston.hometask.patterns.adapter;

public interface Database {
    void connect();
    void executeQuery(String query);
    void disconnect();
}