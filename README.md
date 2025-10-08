# ATM Simulator (Java/Swing)

An academic project developed as part of a university module (team project). This repository contains a simple ATM (Automated Teller Machine) simulator with a Swing-based UI and an in-memory data model. It demonstrates basic GUI programming, event-driven design, and object-oriented patterns.

## Features

- PIN-based login (customer and admin roles)
- Customer menu:
  - Balance inquiry (available balance and total balance)
  - Cash withdrawal (fixed denominations)
  - Deposit (simulated via envelope slot)
- Admin view:
  - Iterate through accounts
  - Add and delete accounts
- Simple, in-memory data store (no external DB)

## Tech Stack

- Language: Java 14 (compatible with newer JDKs in most environments)
- UI: Java Swing
- IDE: Originally built with Eclipse (project files included)

## Project Structure

```
Geldautomat/
  src/                     # Java source files
  bin/                     # Compiled .class files
  .project / .classpath    # Eclipse project configuration
  .settings/               # Eclipse compiler settings (Java 14)
  Bankautomat_UML.pdf      # System UML diagram (high-level design)
```

Main entry point: `Geldautomat/src/GeldautomatRun.java`

## How to Run (Windows, cmd.exe)

Prerequisites:

- Java (JDK) installed and available on PATH

From the `Geldautomat` folder:

```bat
javac -d bin src\*.java
java -cp bin GeldautomatRun
```

If you prefer an IDE (e.g., Eclipse/IntelliJ), simply import as a Java project and run `GeldautomatRun`.

## Demo Accounts

- Customers
  - Kunde1 — PIN: 11111
  - Kunde2 — PIN: 22222
  - Kunde3 — PIN: 33333
- Admin
  - Manager1 — PIN: 00000

Note: Current implementation authenticates by PIN only (no separate account number required).

## Architecture Overview

- `Geldautomat` (Singleton controller) orchestrates UI and transactions
- `Bildschirm` builds Swing views (login, menu, balance, withdrawal, deposit, admin)
- `Tastenfeld` encapsulates numeric keypad panel
- `Datenbank` stores accounts in-memory (`ArrayList<Konto>`)
- `Transaktion` (abstract) with concrete implementations:
  - `SaldoAnfrage` (balance inquiry)
  - `Auszahlung` (withdrawal)
  - `Einzahlung` (deposit)
- `Geldausgabeeinheit` simulates cash cassette
- `Einzahlungsschlitz` simulates a deposit slot
- `Iterator`/`KontoIterator` support admin navigation across accounts

See `Bankautomat_UML.pdf` for the high-level class diagram.

## Limitations (Honest Notes)

- Authentication uses PIN only (for demo simplicity)
- UI and data layers are tightly coupled in some places (e.g., DB reading UI fields)
- Custom iterator and some edge cases in admin navigation could be improved

## Potential Improvements / Roadmap

- Require account number + PIN for login
- Separate UI and data layers (MVC/MVP), avoid UI ↔ data cross-access
- Replace the custom iterator with standard `ListIterator`
- Add Gradle/Maven build for easier CI

## License

This code is provided for demonstration and portfolio purposes. If you plan to reuse it, please credit the original authors and the university project team.
