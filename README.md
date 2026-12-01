<div>
    <h1 style="text-align: center;">NF Recap 1 - Passwortvalidierung</h1>
</div>

## About The Project

Recap Projekt zur Passwortvalidierung um Java Basics Kenntnisse zu prüfen

## Passwort-Policy

Muss-Kriterien:

- Länge >= 8 Zeichen
- mindestens eine Ziffer
- enthält Groß- und Kleinbuchstaben
- kein häufig benutztes Passwort
  ([100k-most-used-passwords-NCSC.txt](https://github.com/danielmiessler/SecLists/blob/master/Passwords/Common-Credentials/100k-most-used-passwords-NCSC.txt))

Optional:

- mindestens ein Sonderzeichen (*, \#, \?, \<, \>)
- mindestens 3 von 4 Zeichengruppen (Groß, Klein, Ziffer, Sonderzeichen)

### Built With

* [![Java](https://img.shields.io/badge/Java-%23ED8B00.svg?logo=openjdk&logoColor=white)](https://www.java.com)

* [![JUnit5](https://img.shields.io/badge/JUnit5-C21325?logo=junit5&logoColor=fff)](https://junit.org/)