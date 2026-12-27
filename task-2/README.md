# Task 2: Text Toolkit

## Overview and Objective

A console-based string analysis utility implemented in Java. Given a sentence from the user, the program performs four text operations—reversal, palindrome checking, vowel counting, and longest-word detection—and displays the results together in a formatted summary.

The objective is to practice Java string handling, character iteration, regular expressions, and basic input validation.

## Features and Functionality

- Reads a full line of text from the user and trims leading/trailing whitespace.
- Handles empty or whitespace-only input gracefully and exits early.
- **Reverses** the trimmed input string character by character.
- **Checks for palindromes**, ignoring spaces, punctuation, and letter case.
- **Counts vowels** (`a`, `e`, `i`, `o`, `u`) case-insensitively.
- **Finds the longest word** after splitting on whitespace and stripping non-alphanumeric characters.
- Displays all results together under a structured summary header.

## Concepts and Java Topics Demonstrated

- `String` manipulation (`trim()`, `isEmpty()`, `toLowerCase()`, `replaceAll()`, `split()`, `charAt()`, `equals()`)
- Mutable character sequences (`StringBuilder.reverse()`)
- Regular expressions (`[^a-zA-Z0-9]`, `\\s+`)
- `for` and enhanced `for-each` loops
- Conditional logic and ternary expressions
- Console input (`java.util.Scanner`, `nextLine()`)

## Technologies Used

- Java (Standard Edition, JDK 11 or later; compatible with earlier JDKs as well)
- Java Standard Library: `java.util.Scanner`

## Project Structure

```text
task-2/
├── TextToolkit.java
└── README.md
```

## How the Program Works

1. Prompts the user with `Enter a sentence: ` and reads the input via `sc.nextLine().trim()`.
2. If the trimmed input is empty, prints `"You didn't enter any text."`, closes the scanner, and returns.
3. **Reverse**: Calls `new StringBuilder(sentence).reverse().toString()`.
4. **Palindrome check**: Removes all non-alphanumeric characters with `replaceAll("[^a-zA-Z0-9]", "")`, converts to lowercase, reverses the cleaned string, and verifies `!cleaned.isEmpty() && cleaned.equals(cleanedReversed)`.
5. **Vowel count**: Lowercases the sentence and iterates through each character, incrementing `vowelCount` for `'a'`, `'e'`, `'i'`, `'o'`, or `'u'`.
6. **Longest word**: Splits the sentence on `\\s+`, strips non-alphanumeric characters from each token, and updates `longestWord` when a token's cleaned length is strictly greater than the current maximum.
7. Prints the original sentence alongside all four results and closes the `Scanner`.

## Instructions to Compile and Execute

From the repository root:

```bash
cd task-2
javac TextToolkit.java
java TextToolkit
```

## Sample Input and Output

### Example 1: Palindrome sentence

Input:

```text
Never odd or even!
```

Output:

```text
Enter a sentence: Never odd or even!

--- Text Analysis Results ---
Original      : Never odd or even!
Reversed      : !neve ro ddo reveN
Palindrome?   : Yes
Vowel Count   : 6
Longest Word  : Never
```

### Example 2: Non-palindrome sentence

Input:

```text
Hello Java world!
```

Output:

```text
Enter a sentence: Hello Java world!

--- Text Analysis Results ---
Original      : Hello Java world!
Reversed      : !dlrow avaJ olleH
Palindrome?   : No
Vowel Count   : 5
Longest Word  : Hello
```

## Important Implementation Details

- The **Reversed** output preserves original casing, spaces, and punctuation, whereas the **Palindrome** check strips all non-alphanumeric characters and ignores case.
- Because the palindrome check requires `!cleaned.isEmpty()`, punctuation-only input (e.g., `!!!`) reports `Palindrome? : No` and `Longest Word : N/A`.
- Only ASCII vowels (`a`, `e`, `i`, `o`, `u`) are counted.
- The longest-word comparison uses strict `>` (`cleanWord.length() > longestWord.length()`), so when multiple words tie for the maximum length, the first one encountered is returned (for example, `Never` and `Hello` above).
- Internal punctuation inside a token is stripped rather than used as a word separator (e.g., `well-known` becomes `wellknown`).
