package de.bartkmq;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class PasswordValidatorTest {

    @Test
    void isValid() {
        assertTrue(PasswordValidator.isValid("fjdsklf*KDAFSLJ53"));
        assertTrue(PasswordValidator.isValid("   tfgh345*'sdfNMKFDN??45   ")); // führendes/abschließendes Passwort

        // langes valides Passwort
        assertTrue(PasswordValidator.isValid("ffgjdsklf*KDAhdFSrtLJ53fjdsklf*KDAFSLJ453fjdsklf*KDAFSLJ53fjsdfdsklf*KDAFSLJ53"));

        assertFalse(PasswordValidator.isValid("password123")); // u.a. keine Großbuchstaben
        assertFalse(PasswordValidator.isValid(""));
        assertFalse(PasswordValidator.isValid("hmkfkmgh")); // nur Kleinbuchstaben
        assertFalse(PasswordValidator.isValid("JFJIOSDFJIOKNLJN")); // nur Großbuchstaben
        assertFalse(PasswordValidator.isValid(null)); // null -> false
        assertFalse(PasswordValidator.isValid("tfgh*'sdfNMKFDN??"));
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
    void containsLowerCase() {
        assertTrue(PasswordValidator.containsLowerCase("abcABC"));
        assertTrue(PasswordValidator.containsLowerCase("aA"));
        assertTrue(PasswordValidator.containsLowerCase("a"));
        assertTrue(PasswordValidator.containsLowerCase("abbbbbbbbb"));

        assertFalse(PasswordValidator.containsLowerCase("A"));
        assertFalse(PasswordValidator.containsLowerCase("ABBBBBBBBBBBBBBBBBB"));
        assertFalse(PasswordValidator.containsLowerCase(""));
    }

    @Test
    void containsUpperCase() {
        assertTrue(PasswordValidator.containsUpperCase("abcABC"));
        assertTrue(PasswordValidator.containsUpperCase("aA"));
        assertTrue(PasswordValidator.containsUpperCase("A"));
        assertTrue(PasswordValidator.containsUpperCase("ABBBBBBBBBBBBBBBBBB"));

        assertFalse(PasswordValidator.containsUpperCase("a"));
        assertFalse(PasswordValidator.containsUpperCase("abbbbbbbbb"));
        assertFalse(PasswordValidator.containsUpperCase(""));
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