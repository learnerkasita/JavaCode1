package com.example.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GreetingTest {

    @Test
    void testGetMessageWithName() {
        Greeting greeting = new Greeting();
        String result = greeting.getMessage("Alice");
        assertEquals("Hello, Alice!", result);
    }

    @Test
    void testGetMessageWithoutName() {
        Greeting greeting = new Greeting();
        String result = greeting.getMessage("");
        assertEquals("Hello, World!", result);
    }
}
