package de.bartkmq;

public class Main {
    static void main() {
        IO.println(">>> Passwortvalidierung <<<");

        var passwort = IO.readln("Bitte gib dein Passwort ein: ");
        IO.println(
                PasswordValidator.isValid(passwort) ?
                        "Passwort validiert"
                        : "Passwort entspricht nicht den Anforderungen!"
        );

    }
}
