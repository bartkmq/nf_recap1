package de.bartkmq;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class PasswordValidatorTest {

    @Test
    void isValid() {
        assertTrue(PasswordValidator.isValid("fjdsklf*KDAFSLJ53"));

        assertFalse(PasswordValidator.isValid("password123"));
        assertFalse(PasswordValidator.isValid(""));
    }

    @Test
    void hasMinLength() {
        assertTrue(PasswordValidator.hasMinLength("abc", 3));
        assertTrue(PasswordValidator.hasMinLength("", 0));
        assertTrue(PasswordValidator.hasMinLength("abc", 2));

        assertFalse(PasswordValidator.hasMinLength("abc", 6));
        assertFalse(PasswordValidator.hasMinLength("", 1));
    }

    @Test
    void containsDigit() {
        assertTrue(PasswordValidator.containsDigit("abc123"));
        assertTrue(PasswordValidator.containsDigit("123"));

        assertFalse(PasswordValidator.containsDigit("abc"));
        assertFalse(PasswordValidator.containsDigit(""));
    }

    @Test
    void containsUpperAndLower() {
        assertTrue(PasswordValidator.containsUpperAndLower("abcABC"));
        assertTrue(PasswordValidator.containsUpperAndLower("aA"));

        assertFalse(PasswordValidator.containsUpperAndLower("a"));
        assertFalse(PasswordValidator.containsUpperAndLower("abbbbbbbbb"));
        assertFalse(PasswordValidator.containsUpperAndLower("A"));
        assertFalse(PasswordValidator.containsUpperAndLower("ABBBBBBBBBBBBBBBBBB"));
        assertFalse(PasswordValidator.containsUpperAndLower(""));
    }

    @ParameterizedTest
    @ValueSource(strings = {"password", "123"})
    void isCommonPassword(String password) {
        assertTrue(PasswordValidator.isCommonPassword(password));
    }

    @Test
    void containsSpecialChar() {
        assertTrue(PasswordValidator.containsSpecialChar("><?#*", "*#?<>"));
        assertTrue(PasswordValidator.containsSpecialChar("", ""));
        assertTrue(PasswordValidator.containsSpecialChar("asdIUHUIhsd*kdk", "*"));

        assertFalse(PasswordValidator.containsSpecialChar("asdIUHUIhsd", "*#?<>"));
        assertFalse(PasswordValidator.containsSpecialChar("", "*#?<>"));
    }
}