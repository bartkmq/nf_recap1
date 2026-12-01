package de.bartkmq;

import java.util.Locale;
import java.util.Set;

public class PasswordValidator {

    public static Set<String> COMMON_PASSWORDS = Set.of("password", "123", "admin", "passwort");

    public static boolean isValid(String password) {
        return hasMinLength(password, 8)
                && containsDigit(password)
                && containsUpperAndLower(password)
                && !isCommonPassword(password)
                && containsSpecialChar(password, "*#?<>");
    }

    protected static boolean hasMinLength(String password, int min) {
        return password.length() >= min;
    }

    protected static boolean containsDigit(String password) {
        return password.chars().anyMatch(Character::isDigit);
    }

    protected static boolean containsUpperAndLower(String password) {
        return password.chars().anyMatch(Character::isUpperCase)
                && password.chars().anyMatch(Character::isLowerCase);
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
