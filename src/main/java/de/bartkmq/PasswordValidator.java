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

        Boolean passesDigitCheck = hasMinLength(password, 8);
        if (!passesDigitCheck) return false;

        Boolean passesLowerCaseCheck = containsLowerCase(password);
        if (!passesLowerCaseCheck) return false;

        Boolean passesUpperCaseCheck = containsUpperCase(password);
        if (!passesUpperCaseCheck) return false;

        Boolean passesCommonPwCheck = !isCommonPassword(password);
        if (!passesCommonPwCheck) return false;

        Boolean passesSpecialCharCheck = containsSpecialChar(password, "*#?<>");
        if (!passesSpecialCharCheck) return false;

        int characterGroups = 0;
        characterGroups += passesDigitCheck ? 1 : 0;
        characterGroups += passesLowerCaseCheck ? 1 : 0;
        characterGroups += passesUpperCaseCheck ? 1 : 0;
        characterGroups += passesSpecialCharCheck ? 1 : 0;
        Boolean passesCharacterGroupCheck = (characterGroups >= 3);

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
        return password.chars().anyMatch(Character::isDigit);
    }

    protected static boolean containsLowerCase(String password) {
        return password.chars().anyMatch(Character::isLowerCase);
    }

    protected static boolean containsUpperCase(String password) {
        return password.chars().anyMatch(Character::isUpperCase);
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
        // .contains kann nur umständlich über jeweils neuen String genutz werden, daher .indexOf
        return password.chars().anyMatch(
                letter -> allowed.indexOf(letter) != -1
        );
    }


}
