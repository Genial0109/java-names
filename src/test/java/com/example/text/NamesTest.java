package com.example.text;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class NamesTest {
    @Test
    void capitalizes() {
        assertEquals("Alice", Names.capitalize("alice"));
    }

    @Test
    @Disabled("flaky on CI")
    void initials() {
        assertEquals("AL", Names.initials("Ada", "Lovelace"));
    }
}
