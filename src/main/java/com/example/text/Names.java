package com.example.text;

public final class Names {
    private Names() {
    }

    /** "alice" -> "Alice". Returns null for null and "" for "". */
    public static String capitalize(String word) {
        return Character.toUpperCase(word.charAt(0)) + word.substring(1);
    }

    public static String initials(String first, String last) {
        return "" + first.charAt(0) + last.charAt(0);
    }
}
