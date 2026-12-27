# Ascent Labs Internship Tasks

A collection of five Java programming tasks completed during my internship at **Ascent Labs**. Each task is organized into its own self-contained folder with the Java source file, any required sample data files, and a dedicated README documenting the implementation, concepts, and usage instructions.

## Overview of Tasks

| Task | Project Name | Description | Documentation |
| --- | --- | --- | --- |
| Task 1 | Number Guessing Game | Console game that picks a random number (1–100), validates integer input, gives high/low feedback, and counts attempts. | [task-1/README.md](task-1/README.md) |
| Task 2 | Text Toolkit | Mini text-analysis CLI that reverses a sentence, checks for palindromes, counts vowels, and finds the longest word. | [task-2/README.md](task-2/README.md) |
| Task 3 | Campus Club Manager | Object-oriented model of club roles (`President`, `Treasurer`, `Volunteer`) extending an abstract `Member` base class with polymorphic summaries and role-specific actions. | [task-3/README.md](task-3/README.md) |
| Task 4 | Mess Bill Splitter | Shared hostel/mess expense tracker using `ArrayList` and `HashMap` to calculate equal splits, net balances, and a greedy settlement plan. | [task-4/README.md](task-4/README.md) |
| Task 5 | Report Card Generator | File I/O utility that reads student marks from `students.txt`, validates records, calculates percentages and grades, and writes `report.txt`. | [task-5/README.md](task-5/README.md) |

## Technologies and Concepts Covered

- **Language:** Java (Standard Edition, standard library only — no external frameworks or dependencies)
- **Core Fundamentals:** Variables, loops, conditionals, formatted console I/O (`Scanner`, `printf`), random number generation (`Random`)
- **String Processing:** `StringBuilder`, regular expressions, tokenization, case-insensitive comparison
- **Object-Oriented Programming:** Abstract classes, inheritance, method overriding, polymorphism, encapsulation
- **Collections Framework:** `List` / `ArrayList`, `Map` / `HashMap`, `List.of()`, iteration, greedy two-pointer settlement logic
- **File I/O & Robustness:** Java NIO (`Path.of`, `Files.readAllLines`, `Files.write`), exception handling (`NoSuchFileException`, `IOException`, `NumberFormatException`, `IllegalArgumentException`), defensive input validation (including `NaN` rejection)

## Prerequisites

- **Java Development Kit (JDK) 11 or later** (required for `String.repeat()` in Task 3, `List.of()` in Task 4, and `Path.of()` / `String.isBlank()` in Task 5)
- A terminal / command prompt with `javac` and `java` available on `PATH`

Verify your installation:

```bash
java -version
javac -version
```

## How to Navigate and Run Individual Projects

Each task is independent and has no external dependencies. Navigate into the desired task folder, compile the `.java` file, and run its main class:

```bash
cd task-1
javac NumberGuessingGame.java
java NumberGuessingGame
```

| Task | Directory | Compile & Run Commands | Notes |
| --- | --- | --- | --- |
| Task 1 | `task-1/` | `javac NumberGuessingGame.java && java NumberGuessingGame` | Interactive console input |
| Task 2 | `task-2/` | `javac TextToolkit.java && java TextToolkit` | Interactive console input |
| Task 3 | `task-3/` | `javac CampusClubManager.java && java CampusClubManager` | Uses built-in sample data |
| Task 4 | `task-4/` | `javac MessBillSplitter.java && java MessBillSplitter` | Uses built-in sample data |
| Task 5 | `task-5/` | `javac ReportCardGenerator.java && java ReportCardGenerator` | Run inside `task-5/` so it finds `students.txt`; writes `report.txt` |

To remove compiled `.class` files later (already ignored by [.gitignore](.gitignore)), delete them inside each task directory.

## Repository Structure

```text
ascent-labs/
├── .gitignore
├── README.md
├── task-1/
│   ├── NumberGuessingGame.java
│   └── README.md
├── task-2/
│   ├── TextToolkit.java
│   └── README.md
├── task-3/
│   ├── CampusClubManager.java
│   └── README.md
├── task-4/
│   ├── MessBillSplitter.java
│   └── README.md
└── task-5/
    ├── ReportCardGenerator.java
    ├── students.txt
    ├── report.txt
    └── README.md
```

## Acknowledgement

Thank you to **Ascent Labs** for the internship opportunity and for designing these progressive, practical Java tasks covering fundamentals, strings, OOP, collections, and file handling.
