# Task 5: Report Card Generator

## Overview and Objective

A Java file-processing utility that reads student names and subject marks from a text file (`students.txt`), validates each record, calculates each student's percentage and letter grade, and writes a formatted report—along with details of any skipped invalid records—to an output file (`report.txt`).

The objective is to practice file I/O, exception handling, and defensive input validation when working with real-world, potentially imperfect data.

## Features and Functionality

- Reads student records from `students.txt` using Java NIO (`java.nio.file.Files`).
- Handles missing input files and I/O errors gracefully with clear console messages.
- Skips blank lines automatically.
- Validates field count, student name presence, numeric mark parsing, and mark range (`0` to `100`, rejecting `NaN` and infinities).
- Logs invalid records with their 1-based line numbers under a `Skipped records:` section instead of aborting the entire batch.
- Calculates each valid student's percentage across 3 subjects and assigns a letter grade.
- Writes the final formatted report to `report.txt`.

## Concepts and Java Topics Demonstrated

- File reading and writing with Java NIO (`Path.of()`, `Files.readAllLines()`, `Files.write()`)
- Exception handling (`NoSuchFileException`, `IOException`, `IllegalArgumentException`, `NumberFormatException`)
- Input parsing and defensive validation (`split(",", -1)`, `trim()`, `isBlank()`, `Double.parseDouble()`)
- Handling IEEE 754 `NaN` safely in range checks
- Collections (`List`, `ArrayList`)
- Formatted output (`String.format`)
- Constants (`private static final int SUBJECTS = 3`)

## Technologies Used

- Java (Standard Edition, JDK 11 or later — uses `Path.of()` and `String.isBlank()`)
- Java Standard Library: `java.io.IOException`, `java.nio.file.*`, `java.util.ArrayList`, `java.util.List`

## Project Structure

```text
task-5/
├── ReportCardGenerator.java
├── students.txt
├── report.txt
└── README.md
```

## How the Program Works

### Input File Format

The program expects `students.txt` in the current working directory. Each non-blank line must be a comma-separated record with **1 student name followed by exactly 3 marks**:

```text
<Name>,<Mark1>,<Mark2>,<Mark3>
```

Whitespace around the name and marks is trimmed before validation. Blank lines are ignored.

### File Reading and Writing

- Input and output paths are defined as `Path.of("students.txt")` and `Path.of("report.txt")`.
- `Files.readAllLines(input)` loads the entire input file into a `List<String>`.
  - If the file does not exist, `NoSuchFileException` is caught, `"Error: file not found: <absolute path>"` is printed, and the program exits without creating `report.txt`.
  - Any other `IOException` while reading prints `"Error reading file: <message>"` and exits.
- After processing all lines, `Files.write(output, report)` writes the header, valid student rows, and (if any errors occurred) the `Skipped records:` section to `report.txt`.
  - On success, prints `"Report written to report.txt"`.
  - Write failures are caught as `IOException` and printed to the console.

### Mark Validation

Each mark is validated in `parseMark(String text, String name)`:

1. Parses the trimmed mark using `Double.parseDouble(text)`. If parsing fails (`NumberFormatException`), throws an `IllegalArgumentException` with `"invalid mark '<text>' for <name>"`.
2. Checks the range with:

   ```java
   if (!(mark >= 0 && mark <= 100)) {
       throw new IllegalArgumentException("mark out of range '" + text + "' for " + name);
   }
   ```

   Writing the condition as a negated conjunction (`!(mark >= 0 && mark <= 100)`) ensures that `NaN` is rejected along with values below `0` or above `100` (since comparisons with `NaN` always evaluate to `false`).

### Invalid Record Handling

Each line is processed inside a `try/catch (IllegalArgumentException e)` block in `main()`, so one bad record does not stop other records from being processed. Records are rejected if:

- `line.split(",", -1)` does not produce exactly `4` fields (`SUBJECTS + 1`): `"expected a name and 3 marks"`.
- The trimmed student name is empty: `"name is missing"`.
- Any mark is non-numeric: `"invalid mark '<text>' for <name>"`.
- Any mark is outside `0`–`100` (or is `NaN`/infinite): `"mark out of range '<text>' for <name>"`.

Rejected records are collected with their 1-based line numbers (`"Line " + (i + 1) + ": " + e.getMessage()`) and appended to `report.txt` under a `Skipped records:` heading (omitted if there are no errors).

### Percentage Calculation

For valid records, the three marks are summed and divided by `SUBJECTS` (`3`):

```java
double percentage = total / SUBJECTS;
```

Percentages are formatted to two decimal places (`%9.2f%%`).

### Grading Criteria

| Percentage (`p`) | Grade |
| --- | --- |
| `p >= 90` | `A+` |
| `80 <= p < 90` | `A` |
| `70 <= p < 80` | `B` |
| `60 <= p < 70` | `C` |
| `40 <= p < 60` | `D` |
| `p < 40` | `F` |

## Instructions to Compile and Execute

Run these commands from inside `task-5/` so the program can locate `students.txt` via its relative path:

```bash
cd task-5
javac ReportCardGenerator.java
java ReportCardGenerator
```

> Executing the program reads `students.txt` and overwrites `report.txt` in the current working directory.

## Sample Input and Output

### Input ([students.txt](students.txt))

```text
Ayush,85,90,78
Priya,92,95,94
Rahul,45,abc,60
Sneha,35,30,28
Amit,70,80
Neha,105,60,70
```

### Console Output

```text
Report written to report.txt
```

### Output File ([report.txt](report.txt))

```text
Name       Percentage  Grade
Ayush          84.33%  A
Priya          93.67%  A+
Sneha          31.00%  F

Skipped records:
Line 3: invalid mark 'abc' for Rahul
Line 5: expected a name and 3 marks
Line 6: mark out of range '105' for Neha
```

## Important Implementation Details

- Using `line.split(",", -1)` preserves trailing empty fields so lines like `Ayush,85,90,` are handled accurately rather than silently dropping the empty field.
- Both `students.txt` and `report.txt` are hardcoded relative filenames; there are no command-line arguments to override them.
- The number of subjects is fixed at `3` (`SUBJECTS = 3`), assuming each subject is graded out of `100`.
- Student names are formatted with `%-10s`, so names longer than 10 characters will push subsequent columns to the right.
- Decimal marks (e.g., `85.5`) are accepted because marks are parsed as `double`.
- `Path.of()` and `String.isBlank()` require JDK 11 or later.
