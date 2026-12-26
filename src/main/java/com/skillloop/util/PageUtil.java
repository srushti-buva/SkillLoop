package com.skillloop.util;

/** Pagination arithmetic. */
public final class PageUtil {
    public static final int PAGE_SIZE = 10;

    private PageUtil() {
    }

    public static int page(String value) {
        try {
            return Math.max(1, Integer.parseInt(value));
        } catch (NumberFormatException e) {
            return 1;
        }
    }

    public static int offset(int page) {
        return (page - 1) * PAGE_SIZE;
    }

    public static int totalPages(int totalRows) {
        return Math.max(1, (totalRows + PAGE_SIZE - 1) / PAGE_SIZE);
    }
}
