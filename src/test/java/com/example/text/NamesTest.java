package com.example.text;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NamesTest {
    @Test
    void capitalizes() {
        assertEquals("Alice", Names.capitalize("alice"));
        assertEquals("B", Names.capitalize("b"));
    }

    @Test
    void initials() {
        assertEquals("AL", Names.initials("Ada", "Lovelace"));
    }

@Test
void nullAndEmpty() {
    assertEquals(null, Names.capitalize(null));
    assertEquals("", Names.capitalize(""));
}
}
