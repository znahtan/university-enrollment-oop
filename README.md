# University Enrollment & Billing System

ITMC212 Object-Oriented Programming final project. We refactored the professor-provided `UniversityLegacySystem.java`, a single 583-line file, into a modular Java application with packages, while keeping the same console behavior.

**Group members:** Buen, Elisha Philline N. · España, John Roniel P. · Manaog, Aira Geahna M. · Pitapit, Tristan Hanz D.

## Status

The refactor is complete. All 7 menu options work the same as the legacy program for valid input, and invalid input no longer crashes the program. The code is pure Java (standard JDK only, no external libraries).

## How to run

You need JDK 17 or newer. Run these from the repository root:

```sh
javac -d out -sourcepath src src/university/app/Main.java
java -cp out university.app.Main
```

To run the original legacy program for comparison:

```sh
javac -d out/legacy legacy/UniversityLegacySystem.java
java -cp out/legacy UniversityLegacySystem
```

Both commands were tested on JDK 21.

## Repository guide

| Path | Purpose |
| --- | --- |
| `src/university/app/Main.java` | Console menu (options 0 to 7) and the program entry point |
| `src/university/model/` | The person classes: `Person`, `Student`, `RegularUndergrad`, `GraduateStudent`, `ExchangeStudent`, `TeachingAssistant`, `ExternalAuditor` |
| `src/university/capability/` | Capability interfaces: `Enrollable`, `Billable`, `Recordable`, `Clearable`, `SpecialUpdatable` |
| `src/university/util/ConsoleInput.java` | Safe number input that asks again instead of crashing |
| `legacy/UniversityLegacySystem.java` | Original professor-provided program, kept unchanged for comparison |
| `docs/` | Documentation notes and AI-use record |

## Design

**Inheritance (IS-A)**

```
Person (abstract)
├── Student (abstract)
│   ├── RegularUndergrad
│   ├── GraduateStudent
│   ├── ExchangeStudent
│   └── TeachingAssistant
└── ExternalAuditor        (a Person, but not a Student: no credit units)
```

**Capabilities (CAN-DO)**

- `Student` implements `Enrollable`, `Billable`, `Recordable` and `Clearable`, so all four student types have them.
- `ExternalAuditor` implements the same four interfaces itself.
- `GraduateStudent`, `ExchangeStudent` and `TeachingAssistant` also implement `SpecialUpdatable`, which menu option 7 uses.

**Main changes from the legacy code**

| Legacy problem | Refactored solution |
| --- | --- |
| Everything in one file | 14 files in 4 packages (`app`, `model`, `capability`, `util`) |
| One fat interface forced on every class | Split into 4 small capability interfaces |
| Public fields that any code could change | All fields `private`; changes go through methods and validated setters |
| Unsafe casts in option 7 (`ClassCastException`) | `SpecialUpdatable` interface plus `instanceof` pattern matching, with no casts |
| Letters typed for a number crashed the program | `ConsoleInput` asks again until a valid number is entered |
| Bad index crashed option 7 | Index is checked before use |
| Zero or negative units, payments and grants accepted | Rejected with an `[ERROR]` message |
| Repeated listing code and fee numbers | `toListingLine()` written once in `Person`; grad fee constants shared with `TeachingAssistant` |

## Known limitations

We kept these behaviors from the legacy program on purpose so that valid input produces the same output:

- The balance starts at 0 until tuition is assessed (option 4), and each new assessment recalculates the balance, so earlier payments are not carried over.
- Paying more than the balance is allowed and gives a negative balance (a credit).
- Dropping a course always subtracts 3 units for undergrad and grad students, and exchange students and TAs keep their units after a drop.
- There is no menu option for dropping a course (the method exists but is not on the menu, same as legacy).
- Exchange student and auditor grants are erased when tuition is recalculated.

## Deliverables

- LaTeX manuscript using the DCS template, with the required sections and appendices
- This public GitHub repository
- Presentation, live demonstration and oral defense
