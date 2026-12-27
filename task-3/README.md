# Task 3: Campus Club Manager

## Overview and Objective

A Java program that models a college club's members and role-based responsibilities using object-oriented programming. A common abstract base class (`Member`) defines shared member attributes and contract methods, while concrete subclasses (`President`, `Treasurer`, and `Volunteer`) implement distinct roles, permissions, and behaviors.

The objective is to demonstrate core OOP principles—encapsulation, abstraction, inheritance, and polymorphism—through a practical campus club scenario.

## Features and Functionality

- Models club members with unique IDs, names, roles, responsibilities, and budget approval permissions.
- Supports three member roles:
  - **President**: Leads meetings, oversees events, represents the club, can approve budgets, and can call meetings.
  - **Treasurer**: Tracks club funds, can approve budgets, and can record expenses if sufficient funds are available.
  - **Volunteer**: Tracks logged service hours, assists with event setup and outreach, and cannot approve budgets.
- Stores all members in a single polymorphic `List<Member>` collection.
- Prints a formatted summary table of all club members and their permissions/responsibilities.
- Demonstrates role-specific methods (`callMeeting` and `recordExpense`).

## Concepts and Java Topics Demonstrated

- Abstraction (`abstract class Member` and abstract methods)
- Inheritance (`extends Member`, constructor chaining with `super(...)`)
- Polymorphism (storing subclasses in `List<Member>` and calling overridden methods via `Member`)
- Encapsulation (`private` fields with public getter methods)
- Method overriding (`@Override`)
- Collections (`List`, `ArrayList`)
- Formatted output (`System.out.printf`, `String.format`, `String.repeat`)

## Technologies Used

- Java (Standard Edition, JDK 11 or later — uses `String.repeat()`)
- Java Standard Library: `java.util.ArrayList`, `java.util.List`

## Project Structure

```text
task-3/
├── CampusClubManager.java
└── README.md
```

## How the Program Works

1. **`Member` (abstract base class)**:
   - Holds `private` fields `name` and `memberId` with getters.
   - Declares abstract methods `getRole()`, `getResponsibilities()`, and `canApproveBudget()`.
   - Provides a concrete `printSummary()` method that calls the overridden methods polymorphically to print a formatted table row.
2. **Role subclasses**:
   - `President`: Sets `canApproveBudget()` to `true` and defines `callMeeting(String topic)`.
   - `Treasurer`: Maintains `private double clubFunds`, sets `canApproveBudget()` to `true`, and defines `recordExpense(double amount, String reason)` which deducts from `clubFunds` only when `amount <= clubFunds`.
   - `Volunteer`: Maintains `private int hoursLogged` and sets `canApproveBudget()` to `false`.
3. **`CampusClubManager.main()`**:
   - Creates sample `President`, `Treasurer`, and two `Volunteer` instances and adds them to a `List<Member>`.
   - Prints a table header and a 105-character divider line, then iterates over `clubMembers` calling `member.printSummary()`.
   - Demonstrates role-specific actions by invoking `president.callMeeting(...)` and `treasurer.recordExpense(...)`.

## Instructions to Compile and Execute

From the repository root:

```bash
cd task-3
javac CampusClubManager.java
java CampusClubManager
```

> Compiling `CampusClubManager.java` produces `.class` files for all classes defined in the file (`Member`, `President`, `Treasurer`, `Volunteer`, and `CampusClubManager`).

## Sample Input and Output

This program uses built-in sample data and requires no user input.

Output:

```text
=== Campus Club Member Summary ===
ID       | Name            | Role         | Budget Permission   | Responsibilities
---------------------------------------------------------------------------------------------------------
CLB-01   | Aarav           | President    | Approve Budget: Yes | Leads meetings, oversees events, and represents the club.
CLB-02   | Priya           | Treasurer    | Approve Budget: Yes | Manages club budget (Current funds: $1500.00).
CLB-03   | Rohan           | Volunteer    | Approve Budget: No  | Assists with event setup and outreach (12 hrs logged).
CLB-04   | Sneha           | Volunteer    | Approve Budget: No  | Assists with event setup and outreach (8 hrs logged).

=== Role-Specific Actions ===
Aarav (President) called a meeting about: Annual Tech Fest Planning
Priya (Treasurer) approved $250.0 for Event Banners & Flyers.
```

## Important Implementation Details

- All five classes (`Member`, `President`, `Treasurer`, `Volunteer`, and `public class CampusClubManager`) live in a single source file.
- Member records and actions are hardcoded in `main()`; there is no interactive menu or file persistence.
- `Treasurer.recordExpense()` displays the raw `double` value (e.g., `$250.0`), whereas `Treasurer.getResponsibilities()` formats `clubFunds` to two decimal places (`$1500.00`).
- `Treasurer.recordExpense()` checks `amount <= clubFunds` (printing `"Insufficient funds for: " + reason` otherwise), but does not reject negative expense amounts.
- The summary table is printed before `treasurer.recordExpense(250.00, ...)` runs, so it shows the initial `$1500.00` balance.
- `"-".repeat(105)` requires JDK 11 or later.
