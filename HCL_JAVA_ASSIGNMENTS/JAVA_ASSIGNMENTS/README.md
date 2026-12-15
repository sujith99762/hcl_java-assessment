# Java Assignments

This directory contains the training examples and practice tasks. The examples are grouped by where they were covered and by subject.

## Folders

| Folder | Contents |
|---|---|
| `CLASS/16-11-2026` to `CLASS/19-11-2026` | Dated in-class exercises |
| `CLASS/CORE_JAVA` | Core language, collections, generics, and memory examples |
| `CLASS/MODERN_JAVA` | Functional interfaces, streams, concurrency, and newer Java features |
| `CLASS/SQL` | SQL concept examples |
| `CLASS/GIT` | Git command and branching notes |
| `TASK/` | Daily practice tasks |
| `TASK/CORE_JAVA` | Core Java exercises and mini-projects |
| `TASK/MODERN_JAVA` | Stream, Optional, and date-time exercises |
| `TASK/SQL` | SQL exercises, including a bus-booking practice database |

## Running Java files

Use JDK 21 for all examples, especially `CLASS/MODERN_JAVA/Java_17_21_Features.java`. Compile a single source file from the repository root and put generated classes in `out/`:

```bash
javac -d out JAVA_ASSIGNMENTS/TASK/Day_1.java
java -cp out Day_1
```

Replace the path and class name for the example you want. Compile examples individually because some exercises use the same simple class name in separate folders.

## Running SQL files

Use a MySQL-compatible client. For example:

```bash
mysql -u root -p < JAVA_ASSIGNMENTS/TASK/SQL/04_Create_And_Insert.sql
```

Some scripts create or reset sample tables. Read the script before running it against a database containing important data.
