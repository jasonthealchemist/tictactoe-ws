package com.svi.utils;

public final class Pagination {

    public static final int DEFAULT_PAGE = 1;

    private Pagination() {
    }

    public static int page(String value) {
        return Math.max(parse(value, DEFAULT_PAGE), 1);
    }

    /**
     * Page size, or 0 meaning "return all records" when the parameter is
     * omitted, blank, invalid, or not positive.
     */
    public static int size(String value) {
        if (value == null || value.trim().isEmpty()) {
            return 0;
        }
        try {
            return Math.max(Integer.parseInt(value.trim()), 0);
        } catch (NumberFormatException e) {
            return 0;
        }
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
