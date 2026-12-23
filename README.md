# Library Management System (Java Swing)

A desktop library inventory application written in **pure Java** using **Swing**, structured with a layered Object-Oriented architecture (`model`, `service`, `ui`).

## Overview

This project models library items through an OOP inheritance hierarchy and provides a graphical desktop interface for managing inventory without external libraries or database servers.

## Architecture

- `src/Main.java` — Entry point; launches Swing UI on the EDT via `SwingUtilities.invokeLater`
- `src/model/LibraryItem.java`, `Book.java`, `Magazine.java` — Domain inheritance hierarchy
- `src/service/LibraryManager.java` — Core business logic and inventory management
- `src/ui/LibraryGUI.java` — Swing desktop interface

### Technical Decisions

- **Separation of Concerns:** Domain models (`model`), application logic (`service`), and presentation (`ui`) are isolated into distinct packages.
- **Swing Event Dispatch Thread (EDT):** `Main.java` initializes the UI via `SwingUtilities.invokeLater` to follow Swing thread-safety conventions.

## Requirements

- Java Development Kit (JDK) 17 or later

## Compile & Run

    git clone https://github.com/karim17-xd/libararymangement.git
    cd libararymangement
    mkdir -p out
    javac -d out $(find src -name "*.java")
    java -cp out Main

## Limitations & Future Improvements

- Add persistent storage (JSON file or SQLite/PostgreSQL) so inventory survives restarts.
- Introduce a Maven or Gradle build file and JUnit unit tests for `LibraryManager`.
