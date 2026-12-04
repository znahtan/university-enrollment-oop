# University Enrollment & Billing System

ITMC212 Object-Oriented Programming final project: refactor the professor-provided UniversityLegacySystem.java into a modular, maintainable Java application while preserving its console functionality.

## Current status

Repository setup is ready. The original professor-provided Java source is preserved in legacy/UniversityLegacySystem.java. Refactoring has not started. The group must audit the baseline and agree on the design before dividing implementation tasks.

## Scope

Support regular undergraduates, graduate students, international exchange students, teaching assistants, and external auditors. Preserve listing and registration, course enrollment and dropping, tuition and stipend assessment, grants and discounts, payments, records and clearance, and special administrative updates.

Use pure console-based Java with the standard JDK and no external libraries. Improve modularization, encapsulation, capability interfaces, inheritance or composition, and safe polymorphism. Explain the chosen architecture in the manuscript.

## Repository guide

| Path | Purpose |
| --- | --- |
| README.md | Project overview and setup |
| CONTRIBUTING.md | Beginner GitHub workflow and task log |
| docs/ | Documentation outline, audit worksheet, and AI-use record |
| legacy/UniversityLegacySystem.java | Original professor-provided program for audit and comparison |
| .gitignore | Excludes compiled Java output and local IDE files |

Keep the original source in legacy/ unchanged for comparison. Place the refactored application in src/ once the group agrees on the design; that folder is not populated yet.

## Getting started

1. Install a JDK, Git, and VS Code with Extension Pack for Java.
2. Clone this repository in VS Code using Git: Clone.
3. Read [the collaboration guide](CONTRIBUTING.md).
4. Run the original source and record findings using [the audit worksheet](docs/README.md).

Compile and run the original program from the repository root:

```sh
javac -d out/legacy legacy/UniversityLegacySystem.java
java -cp out/legacy UniversityLegacySystem
```

Compilation has not been verified in this setup.

## Deliverables

- LaTeX manuscript using the professor-provided DCS template, with all required sections and appendices
- Public GitHub repository containing the organized codebase and navigation instructions
- Presentation and live demonstration, with all members prepared for defense questions

Use Overleaf for the manuscript and VS Code Live Share for live group coding. Commit meaningful checkpoints to GitHub for version history.
