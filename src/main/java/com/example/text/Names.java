package com.example.text;

public final class Names {
    private Names() {
    }

    /** "alice" -> "Alice". Returns null for null and "" for "". */
    public static String capitalize(String name) {
        if (name == null || name.isEmpty()) {
            return name;
        }
        return Character.toUpperCase(name.charAt(0)) + name.substring(1);
    }

    public static String initials(String first, String last) {
        return "" + first.charAt(0) + last.charAt(0);
    }
}
