<div>
    <h1 style="text-align: center;">NF Recap 1 - Passwortvalidierung</h1>
</div>

[![Java CI with Maven](https://github.com/bartkmq/nf_recap1/actions/workflows/main.yml/badge.svg)](https://github.com/bartkmq/nf_recap1/actions/workflows/main.yml)

## About The Project

Recap Projekt zur Passwortvalidierung um Java Basics Kenntnisse zu prüfen

## Passwort-Policy

- Länge >= 8 Zeichen
- mindestens eine Ziffer
- enthält Groß- und Kleinbuchstaben
- kein häufig benutztes Passwort
- mindestens ein Sonderzeichen (*, \#, \?, \<, \>)
- mindestens 3 von 4 Zeichengruppen (Groß, Klein, Ziffer, Sonderzeichen)

## Nutzung

- API: Boolean PasswordValidator.isValid(String password)
- CLI: Passwort auf Anfrage eingeben

## Build/Run/Tests

- lokal: `mvn clean verify`
- Artefakt: `mvn package`

### Built With

* [![Java](https://img.shields.io/badge/Java-%23ED8B00.svg?logo=openjdk&logoColor=white)](https://www.java.com)

* [![JUnit6](https://img.shields.io/badge/JUnit6-C21325?color=green)](https://junit.org/)