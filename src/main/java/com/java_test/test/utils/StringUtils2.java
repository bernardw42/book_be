package com.java_test.test.utils;

public class StringUtils2 {
    private StringUtils2() {}

    public static String nullIfBlank(String s) {
        if (s == null) return null;
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }
}
