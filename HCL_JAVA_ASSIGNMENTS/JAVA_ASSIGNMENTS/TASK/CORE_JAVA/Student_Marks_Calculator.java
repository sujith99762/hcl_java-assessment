
/*
Question: Data Types and Operators

Scenario:
A college wants to calculate the result of a student
using marks of 5 subjects.

Requirements:
1. Store student details using different primitive data types.
2. Store the 5 subject marks in an array.
3. Calculate total and percentage (arithmetic operators).
4. Check pass / fail using relational and logical operators.
5. Show type casting (widening and narrowing).
6. Use a constant (final) for the pass mark.
7. Show increment, compound assignment and ternary operators.

Concepts:
byte, short, int, long, float, double, char, boolean,
array, final, casting, operators.
*/

class Student_Marks_Calculator {

    // 6. Constant
    static final int PASS_MARK = 35;

    public static void main(String[] args) {

        // 1. Primitive data types
        int rollNo = 493;
        char section = 'A';
        byte semester = 5;
        short year = 2026;
        long phone = 9876543210L;
        float attendance = 87.5f;
        boolean hostler = true;

        System.out.println("Roll No    : " + rollNo);
        System.out.println("Section    : " + section);
        System.out.println("Semester   : " + semester);
        System.out.println("Year       : " + year);
        System.out.println("Phone      : " + phone);
        System.out.println("Attendance : " + attendance + "%");
        System.out.println("Hostler    : " + hostler);

        // 2. Marks array
        int[] marks = {78, 64, 91, 33, 85};
        String[] subjects = {"Java", "DBMS", "Maths", "Physics", "English"};

        // 3. Total and percentage
        int total = 0;
        for (int i = 0; i < marks.length; i++) {
            total += marks[i];          // compound assignment
        }

        double percentage = (double) total / marks.length;   // widening cast

        System.out.println("\nTotal Marks : " + total + " / " + (marks.length * 100));
        System.out.println("Percentage  : " + percentage);

        // 4. Pass / fail check for every subject
        boolean allPassed = true;

        for (int i = 0; i < marks.length; i++) {
            if (marks[i] < PASS_MARK) {
                System.out.println("Failed in " + subjects[i] + " (" + marks[i] + ")");
                allPassed = false;
            }
        }

        boolean distinction = allPassed && percentage >= 75;
        System.out.println("All Passed  : " + allPassed);
        System.out.println("Distinction : " + distinction);

        // 5. Narrowing cast (decimal part is lost)
        int roundedDown = (int) percentage;
        System.out.println("\nPercentage as int : " + roundedDown);

        // 7. Ternary, increment, modulus
        String result = allPassed ? "PASS" : "FAIL";
        System.out.println("Result : " + result);

        int count = 0;
        count++;
        ++count;
        System.out.println("Count after ++ twice : " + count);

        System.out.println("Is total even? " + (total % 2 == 0));
    }
}
