package com.example.bsn_validator;

public class BsnValidator {
    private static final int BSN_LENGTH = 9;

    public static boolean isValid(String bsn) {
        if (bsn == null || bsn.isEmpty()) {
            return false;
        }

        if (bsn.length() != BSN_LENGTH) {
            return false;
        }

        if (!bsn.matches("\\d{9}")) {
            return false;
        }

        if (bsn.equals("000000000")) {
            return false;
        }

        int sum = 0;
        for (int i = 0; i < 8; i++) {
            int digit = Character.getNumericValue(bsn.charAt(i));
            sum += digit * (9 - i);
        }
        int lastDigit = Character.getNumericValue(bsn.charAt(8));
        sum += lastDigit * -1;

        return sum % 11 == 0;
    }
}
