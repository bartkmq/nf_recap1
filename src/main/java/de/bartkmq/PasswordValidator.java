package de.bartkmq;

import java.util.Locale;
import java.util.Set;

public class PasswordValidator {

    public static final Set<String> COMMON_PASSWORDS = Set.of("password", "123", "admin", "passwort");

    /// @param password Das zu prüfende Passwort
    /// @return True wenn nicht-null und gültig, ansonsten False
    public static boolean isValid(String password) {
        if (password == null) {
            return false;
        }

        boolean passesDigitCheck = hasMinLength(password, 8);
        if (!passesDigitCheck) return false;

        boolean passesLowerCaseCheck = containsLowerCase(password);
        if (!passesLowerCaseCheck) return false;

        boolean passesUpperCaseCheck = containsUpperCase(password);
        if (!passesUpperCaseCheck) return false;

        boolean passesCommonPwCheck = !isCommonPassword(password);
        if (!passesCommonPwCheck) return false;

        boolean passesSpecialCharCheck = containsSpecialChar(password, "*#?<>");
        if (!passesSpecialCharCheck) return false;

        int characterGroups = 0;
        characterGroups += passesDigitCheck ? 1 : 0;
        characterGroups += passesLowerCaseCheck ? 1 : 0;
        characterGroups += passesUpperCaseCheck ? 1 : 0;
        characterGroups += passesSpecialCharCheck ? 1 : 0;
        boolean passesCharacterGroupCheck = (characterGroups >= 3);

        return passesDigitCheck
                && passesLowerCaseCheck
                && passesUpperCaseCheck
                && passesCommonPwCheck
                && passesSpecialCharCheck
                && passesCharacterGroupCheck;
    }

    protected static boolean hasMinLength(String password, int min) {
        return password.length() >= min;
    }

    protected static boolean containsDigit(String password) {
        boolean doesContainDigit = false;
        for (char c : password.toCharArray()) {
            if (Character.isDigit(c)) doesContainDigit = true;
        }
        return doesContainDigit;
        //return password.chars().anyMatch(Character::isDigit);
    }

    protected static boolean containsLowerCase(String password) {
        boolean doesContainLowerCase = false;
        for (char c : password.toCharArray()) {
            if (Character.isLowerCase(c)) doesContainLowerCase = true;
        }
        return doesContainLowerCase;
        //return password.chars().anyMatch(Character::isLowerCase);
    }

    protected static boolean containsUpperCase(String password) {
        boolean doesContainUpperCase = false;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) doesContainUpperCase = true;
        }
        return doesContainUpperCase;
        //return password.chars().anyMatch(Character::isUpperCase);
    }


    protected static boolean isCommonPassword(String password) {
        var passwordTrimmed = password.trim();
        return COMMON_PASSWORDS.contains(passwordTrimmed)
                || COMMON_PASSWORDS.contains(passwordTrimmed.toLowerCase(Locale.ROOT))
                || COMMON_PASSWORDS.contains(passwordTrimmed.toUpperCase(Locale.ROOT));
    }

    protected static boolean containsSpecialChar(String password, String allowed) {
        // leere Allowlist ist immer Wahr
        if (allowed.isEmpty())
            return true;

        boolean doesContainSpecialChar = false;
        for (char c : password.toCharArray()) {
            if (allowed.contains(Character.toString(c))) {
                doesContainSpecialChar = true;
            }
        }
        return doesContainSpecialChar;

        // .contains kann nur umständlich über jeweils neuen String genutz werden, daher .indexOf
        //return password.chars().anyMatch(
        //        letter -> allowed.indexOf(letter) != -1
        //);
    }


}
