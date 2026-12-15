# HCL Java Assignments

Coursework and practice programs from HCL Phase 1 Java training (November 2026). The repository includes in-class examples, daily tasks, Core Java, modern Java, SQL, and Git notes.

## Repository layout

```text
JAVA_ASSIGNMENTS/
├── CLASS/
│   ├── 16-11-2026/       # Calculator and OTP examples
│   ├── 17-11-2026/       # Functional interface and stream examples
│   ├── 18-11-2026/       # Employee stream examples
│   ├── 19-11-2026/       # Optional and date-time example
│   ├── CORE_JAVA/        # Core language, collections, memory, generics
│   ├── GIT/              # Git command and branching notes
│   ├── MODERN_JAVA/      # Lambdas, streams, concurrency, Java 17–21
│   └── SQL/              # Database concepts and query examples
└── TASK/
    ├── CORE_JAVA/        # Core Java practice problems
    ├── MODERN_JAVA/      # Stream, Optional, and date-time tasks
    └── SQL/              # SQL practice scripts
```

The `JAVA_ASSIGNMENTS` folders include README guides with topic indexes and run instructions. Compile assignment examples individually so each exercise stays easy to follow.

## Requirements

- JDK 21 is recommended. The Java 17–21 feature example uses Java 21 pattern matching for `switch` and record patterns.
- A MySQL-compatible client is needed for the SQL scripts.
- Git is needed to run the Git examples.

Check the installed Java tools with:

```text
java -version
javac -version
```

## Run a Java assignment

Compile and run from the repository root, replacing the path and class name with the assignment you want:

```bash
javac -d out JAVA_ASSIGNMENTS/TASK/Day_1.java
java -cp out Day_1
```

For a file in a nested folder:

```bash
javac -d out JAVA_ASSIGNMENTS/TASK/CORE_JAVA/Atm_Withdrawal.java
java -cp out Atm_Withdrawal
```

On Windows PowerShell, use the same commands with the same `/` paths. Each source file has its own class name; compile one example at a time unless a folder's guide says otherwise.

## Run an SQL script

From the repository root, for example:

```bash
mysql -u root -p < JAVA_ASSIGNMENTS/TASK/SQL/04_Create_And_Insert.sql
```

You can also open the `.sql` file in MySQL Workbench and run it. Review scripts before execution: some examples create or drop sample databases and tables.

## Topics covered

- **Core Java:** platform/JVM basics, data types, operators, control flow, OOP, exceptions, collections, generics, and memory.
- **Modern Java:** functional interfaces, lambdas, streams, Optional, the Date-Time API, concurrency, and Java 17–21 language features.
- **SQL:** keys, constraints, relationships, normalization, data changes, filtering, and joins.
- **Git:** commands, branches, and merge versus rebase.

## Contributing

Keep examples focused on one topic, use descriptive file names, include a short assignment description, and avoid committing generated `.class` files. See `.gitignore` for generated-file rules.
