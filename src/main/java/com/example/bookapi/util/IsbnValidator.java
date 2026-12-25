package com.example.bookapi.util;

public final class IsbnValidator {

    private IsbnValidator() {
    }

    public static boolean isValid(String isbn) {
        if (isbn == null) {
            return false;
        }

        String digits = isbn.replace("-", "");
        if (!digits.matches("\\d{13}")) {
            return false;
        }

        int sum = 0;
        for (int i = 0; i < 12; i++) {
            int d = digits.charAt(i) - '0';
            sum += (i % 2 == 0) ? d : d * 3;
        }
        return (10 - sum % 10) % 10 == digits.charAt(12) - '0';
    }
}
