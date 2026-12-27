# Task 4: Mess Bill Splitter

## Overview and Objective

A Java console application that tracks shared hostel or mess expenses among roommates, computes each person's net balance, and generates a settlement plan showing who owes whom.

The objective is to gain hands-on experience with the Java Collections Framework (`ArrayList` and `HashMap`), iteration, state updates, and basic algorithmic problem-solving.

## Features and Functionality

- Initializes a group of roommates with a starting balance of `0.0`.
- Logs shared expenses with payer name, amount, and description in an `ArrayList<Expense>`.
- Validates that the payer is a known roommate before recording an expense.
- Splits each expense equally across all roommates and updates net balances in a `HashMap<String, Double>`.
- Displays:
  - All logged expenses, total mess bill, and per-person share.
  - Each roommate's net balance (to receive, owes, or settled up).
  - A step-by-step settlement plan specifying exact payments between debtors and creditors.

## Concepts and Java Topics Demonstrated

- Java Collections Framework: `List` / `ArrayList`, `Map` / `HashMap`, `Map.Entry`, `List.of()`
- Helper/model classes (`Expense` with `toString()` override, `SettlementEntry`)
- Encapsulation (`private` fields and getters in `Expense` and `MessBillSplitter`)
- Iterating and updating maps and lists
- Greedy two-pointer matching algorithm for debt settlement
- Formatted console output (`System.out.printf`, `String.format`)

## Technologies Used

- Java (Standard Edition, JDK 11 or later; uses `List.of()` introduced in Java 9)
- Java Standard Library: `java.util.ArrayList`, `java.util.HashMap`, `java.util.List`, `java.util.Map`

## Project Structure

```text
task-4/
├── MessBillSplitter.java
└── README.md
```

## How the Program Works

1. **Initialization**: The `MessBillSplitter(List<String> roommates)` constructor copies the roommate list, initializes an empty `ArrayList<Expense>`, and populates `balances` (`HashMap<String, Double>`) with `0.0` for each roommate.
2. **Adding an expense (`addExpense`)**:
   - Checks `balances.containsKey(paidBy)`. If unknown, prints `"Unknown roommate: " + paidBy` and returns without modifying state.
   - Appends a new `Expense` to `expenses`.
   - Computes `splitAmount = amount / roommates.size()`.
   - Updates every roommate's balance: adds `amount - splitAmount` to the payer and subtracts `splitAmount` from everyone else.
3. **Printing the summary (`printSummary`)**:
   - Prints every logged `Expense` along with the total bill and per-person share.
   - Iterates over `balances.entrySet()` and classifies each roommate as receiving (`> 0.01`), owing (`< -0.01`), or settled up.
4. **Generating the settlement plan (`settleDebts`)**:
   - Separates roommates into `debtors` (negative balance stored as positive magnitude) and `creditors` (positive balance).
   - Uses two indices (`i` and `j`) to match debtors and creditors greedily, paying `Math.min(debtor.amount, creditor.amount)` at each step and advancing an index when the remaining amount drops below `0.01`.

## Instructions to Compile and Execute

From the repository root:

```bash
cd task-4
javac MessBillSplitter.java
java MessBillSplitter
```

> Compiling `MessBillSplitter.java` produces `.class` files for `Expense`, `SettlementEntry`, and `MessBillSplitter`.

## Sample Input and Output

This program runs with built-in sample data (four roommates: `Aarav`, `Priya`, `Rohan`, `Sneha`, and three expenses) and requires no user input.

Output:

```text
=== Logged Expenses ===
Aarav      paid Rs.1200.00  for Weekly Groceries
Priya      paid Rs.600.00   for Gas Cylinder Refill
Rohan      paid Rs.200.00   for Milk & Bread
Total Mess Bill: Rs.2000.00 (Rs.500.00 per person)

=== Net Balances ===
Priya      should receive Rs.100.00
Aarav      should receive Rs.700.00
Sneha      owes           Rs.500.00
Rohan      owes           Rs.300.00

=== Who Owes Whom (Settlement Plan) ===
Sneha pays Priya: Rs.100.00
Sneha pays Aarav: Rs.400.00
Rohan pays Aarav: Rs.300.00
```

> Because `balances` is stored in a `HashMap`, the iteration order in **Net Balances** and the exact pairing order in **Who Owes Whom** can vary across JVM runs or Java versions, though the net amounts remain equivalent.

## Important Implementation Details

- A floating-point tolerance of `0.01` is used when determining whether a roommate owes money, should receive money, or is settled up, avoiding tiny rounding artifacts (such as `0.0000000000001`).
- Every expense is split equally among all roommates; custom per-person splits are not implemented.
- Currency is formatted in Indian Rupees (`Rs.`) to two decimal places.
- Sample roommates and expenses are hardcoded in `main()`; there is no interactive input or persistence.
- Unknown payers are rejected, but negative/zero expense amounts and an empty `roommates` list are not explicitly guarded against.
