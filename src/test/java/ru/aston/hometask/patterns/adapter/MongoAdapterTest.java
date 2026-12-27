package ru.aston.hometask.patterns.adapter;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertTrue;

class MongoAdapterTest {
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
    void shouldDelegateConnectToMongoDriver() {
        new MongoAdapter().connect();

        assertTrue(out.toString().contains("Mongo: opening connection -> mongodb://localhost:27017/mydb"));
    }

    @Test
    void shouldWrapQueryIntoJsonCommandWhenExecuteQuery() {
        new MongoAdapter().executeQuery("SELECT * FROM users");

        assertTrue(out.toString().contains("Mongo: running command -> { \"command\": \"SELECT * FROM users\" }"));
    }

    @Test
    void shouldDelegateDisconnectToMongoDriver() {
        new MongoAdapter().disconnect();

        assertTrue(out.toString().contains("Mongo: closed"));
    }
}