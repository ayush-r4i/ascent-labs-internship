# Task 1: Number Guessing Game

## Overview and Objective

A console-based number guessing game implemented in Java. The program picks a random integer between `1` and `100` (inclusive) and prompts the user to guess it, giving feedback after each attempt until the correct number is found.

This was the introductory internship task at Ascent Labs, focused on building a working interactive Java program using core control flow and console I/O.

## Features and Functionality

- Generates a random target integer from `1` to `100` (inclusive).
- Accepts repeated guesses from the user via standard input.
- Rejects non-integer inputs without crashing or counting them as attempts.
- Reports whether each guess is too low, too high, or correct.
- Tracks and displays the total number of valid attempts taken to guess the number.

## Concepts and Java Topics Demonstrated

- Variables and primitive data types (`int`)
- `while` loop and `continue` statement
- Conditional branching (`if` / `else if` / `else`)
- Random number generation (`java.util.Random`)
- Console input and input validation (`java.util.Scanner`, `hasNextInt()`)
- Resource cleanup (`scanner.close()`)

## Technologies Used

- Java (Standard Edition, JDK 11 or later; compatible with earlier JDKs as well)
- Java Standard Library: `java.util.Random`, `java.util.Scanner`

## Project Structure

```text
task-1/
├── NumberGuessingGame.java
└── README.md
```

## How the Program Works

1. Initializes a `Random` instance and a `Scanner` reading from `System.in`.
2. Selects `target` using `random.nextInt(100) + 1` (producing a value in `1`–`100`).
3. Enters a `while (guess != target)` loop:
   - Prompts the user with `Enter your guess: `.
   - Checks `scanner.hasNextInt()`. If the token is not a whole number, prints an error message, consumes the invalid token with `scanner.next()`, and skips to the next iteration without incrementing `attempts`.
   - Reads the integer guess and increments `attempts`.
   - Compares `guess` against `target` and prints `"Too low! Try again."`, `"Too high! Try again."`, or the winning message with the attempt count.
4. Closes the `Scanner` once the correct number is guessed.

## Instructions to Compile and Execute

From the repository root:

```bash
cd task-1
javac NumberGuessingGame.java
java NumberGuessingGame
```

## Sample Input and Output

> Because the target number is randomly generated on each run, the output below is an illustrative example showing the exact prompts and messages printed by the program.

```text
I've picked a number between 1 and 100. Can you guess it?
Enter your guess: 50
Too high! Try again.
Enter your guess: abc
Please enter a valid whole number.
Enter your guess: 25
Too low! Try again.
Enter your guess: 37
Too low! Try again.
Enter your guess: 42
Correct! You guessed it in 4 attempts.
```

## Important Implementation Details

- `random.nextInt(100)` returns a value from `0` to `99`, so adding `1` shifts the range to `1`–`100`.
- Non-integer tokens are discarded with `scanner.next()`, preventing an infinite loop on invalid input. However, whitespace-separated invalid tokens (e.g., `foo bar`) are handled one token at a time.
- Out-of-range integers (such as `0` or `150`) are not rejected; they still increment `attempts` and receive a `"Too low!"` or `"Too high!"` hint.
- The success message always prints `"attempts"` in plural form (even when solved in `1` attempt).
- The game plays a single round per execution; run the program again to start a new game.
