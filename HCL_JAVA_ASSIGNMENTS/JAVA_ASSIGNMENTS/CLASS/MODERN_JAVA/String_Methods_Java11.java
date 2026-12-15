
/*
Topic: New String Methods (Java 11 to Java 15)

Scenario:
A registration form receives raw user input with extra
spaces and empty fields. Clean and format the data.

Requirements:
1. isBlank()  vs isEmpty()           (Java 11)
2. strip(), stripLeading(), stripTrailing() vs trim()  (Java 11)
3. repeat()                          (Java 11)
4. lines()   - split a multi-line address into lines (Java 11)
5. indent()  - add / remove indentation (Java 12)
6. transform() - apply a function on a String (Java 12)
7. formatted() - like String.format (Java 15)
8. chars() / String.join() for small extra practice.
*/

import java.util.stream.*;

class String_Methods_Java11 {

    public static void main(String[] args) {

        String emptyField = "";
        String spacesField = "    ";
        String nameInput = "   Shakeel Khan   ";   //   is a unicode space

        // 1.
        System.out.println("1. isEmpty / isBlank");
        System.out.println("   \"\"     -> isEmpty " + emptyField.isEmpty() + ", isBlank " + emptyField.isBlank());
        System.out.println("   \"    \" -> isEmpty " + spacesField.isEmpty() + ", isBlank " + spacesField.isBlank());

        // 2.
        System.out.println("\n2. trim vs strip");
        System.out.println("   trim()          : [" + nameInput.trim() + "]  <- unicode space stays");
        System.out.println("   strip()         : [" + nameInput.strip() + "]");
        System.out.println("   stripLeading()  : [" + nameInput.stripLeading() + "]");
        System.out.println("   stripTrailing() : [" + nameInput.stripTrailing() + "]");

        // 3.
        System.out.println("\n3. repeat()");
        System.out.println("   " + "=".repeat(25));
        System.out.println("   " + "Ha".repeat(3));

        // 4.
        String address = "Door No 4-12\nNear Bus Stand\nGuntur\nAndhra Pradesh";
        System.out.println("\n4. lines() -> count = " + address.lines().count());
        address.lines()
               .map(line -> "   > " + line)
               .forEach(System.out::println);

        // 5.
        System.out.println("\n5. indent(4):");
        System.out.print("Name\nBranch\n".indent(4));
        System.out.print("        far right\n".indent(-6));

        // 6.
        String cleaned = "  pathan shakeel khan "
            .transform(String::strip)
            .transform(String::toUpperCase)
            .transform(s -> s.replace(" ", "_"));
        System.out.println("\n6. transform(): " + cleaned);

        // 7.
        String msg = "Dear %s, your roll number is %d and CGPA is %.2f".formatted("Shakeel", 493, 8.756);
        System.out.println("\n7. formatted(): " + msg);

        // 8.
        long vowels = "Registration".chars()
            .filter(c -> "aeiouAEIOU".indexOf(c) >= 0)
            .count();
        System.out.println("\n8. Vowels in 'Registration': " + vowels);
        System.out.println("   join(): " + String.join(" | ", "Java", "SQL", "Git"));
        System.out.println("   Upper words: "
            + Stream.of("edge", "malware", "iot").map(String::toUpperCase).collect(Collectors.joining(", ")));
    }
}
