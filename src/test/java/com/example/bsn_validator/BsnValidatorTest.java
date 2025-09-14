package com.example.bsn_validator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BsnValidatorTest {

    @Test
    void Valid_bsn_returns_true() {
        String validBsn = "427313004";
        boolean result = BsnValidator.isValid(validBsn);
        assertTrue(result);
    }

    @Test
    void Invalid_bsn_wrong_checksum_returns_false() {
        String invalidBsn = "111111111";
        assertFalse(BsnValidator.isValid(invalidBsn));
    }

    @Test
    void Bsn_too_short_returns_false() {
        assertFalse(BsnValidator.isValid("12345"));
    }

    @Test
    void Bsn_too_long_returns_false() {
        assertFalse(BsnValidator.isValid("1234567890"));
    }

    @Test
    void Bsn_with_letters_returns_false() {
        assertFalse(BsnValidator.isValid("1234A6782"));
    }

    @Test
    void Null_bsn_returns_false() {
        assertFalse(BsnValidator.isValid(null));
    }

    @Test
    void Empty_bsn_returns_false() {
        assertFalse(BsnValidator.isValid(""));
    }

    @Test
    void All_zeros_bsn_returns_false() {
        assertFalse(BsnValidator.isValid("000000000"));
    }

    @Test
    void First_number_zero_bsn_returns_true() {
        assertTrue(BsnValidator.isValid("012345678"));
    }
}
