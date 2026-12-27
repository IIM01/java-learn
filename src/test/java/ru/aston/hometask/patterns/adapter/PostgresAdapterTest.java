package ru.aston.hometask.patterns.adapter;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertTrue;

class PostgresAdapterTest {
    private final ByteArrayOutputStream out = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(out));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void shouldDelegateConnectToPostgresDriver() {
        new PostgresAdapter().connect();

        assertTrue(out.toString().contains("Postgres: connecting to jdbc:postgresql://localhost:5432/mydb as admin"));
    }

    @Test
    void shouldDelegateExecuteQueryToPostgresDriver() {
        new PostgresAdapter().executeQuery("SELECT * FROM users");

        assertTrue(out.toString().contains("Postgres: executing SQL -> SELECT * FROM users"));
    }

    @Test
    void shouldDelegateDisconnectToPostgresDriver() {
        new PostgresAdapter().disconnect();

        assertTrue(out.toString().contains("Postgres: disconnected"));
    }
}