package com.wabi.amazon.swing.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class Money {

    private Money() {
    }

    public static String format(long cents) {
        BigDecimal value = BigDecimal.valueOf(cents).movePointLeft(2);
        return "$" + value.setScale(2, RoundingMode.HALF_UP).toPlainString();
    }

    public static long parse(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("price is required");
        }
        String cleaned = input.trim().replace("$", "").replace(",", "");
        BigDecimal value = new BigDecimal(cleaned).movePointRight(2).setScale(0, RoundingMode.HALF_UP);
        if (value.signum() < 0) {
            throw new IllegalArgumentException("price must be >= 0");
        }
        return value.longValueExact();
    }
}
