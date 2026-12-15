package com.svi.utils;

public final class Pagination {

    public static final int DEFAULT_PAGE = 1;
    public static final int DEFAULT_SIZE = 10;
    public static final int MAX_SIZE = 100;

    private Pagination() {
    }

    public static int page(String value) {
        return Math.max(parse(value, DEFAULT_PAGE), 1);
    }

    public static int size(String value) {
        int size = parse(value, DEFAULT_SIZE);
        if (size < 1) {
            return DEFAULT_SIZE;
        }
        return Math.min(size, MAX_SIZE);
    }

    private static int parse(String value, int fallback) {
        if (value == null) {
            return fallback;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return fallback;
        }
    }
}