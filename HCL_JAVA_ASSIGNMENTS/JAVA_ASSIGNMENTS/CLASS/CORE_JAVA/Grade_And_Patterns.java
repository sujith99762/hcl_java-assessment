
/*
Topic: Conditions and Loops

Requirements:
1. Find the grade of a student using if - else if - else.
2. Print the day name from the day number using switch.
3. Print the multiplication table of 7 using for loop.
4. Find the sum of digits of a number using while loop.
5. Show a menu at least once using do-while loop.
6. Print prime numbers between 1 and 30
   (use continue and break).
7. Print a star pyramid using nested loops.

Concepts:
if-else, switch, for, while, do-while,
break, continue, nested loops.
*/

class Grade_And_Patterns {
    public static void main(String[] args) {

        // 1. Grade using if - else if
        int marks = 82;
        char grade;

        if (marks >= 90) {
            grade = 'O';
        } else if (marks >= 80) {
            grade = 'A';
        } else if (marks >= 70) {
            grade = 'B';
        } else if (marks >= 50) {
            grade = 'C';
        } else {
            grade = 'F';
        }
        System.out.println("1. Marks " + marks + " -> Grade " + grade);

        // 2. Switch statement
        int day = 3;
        String dayName;

        switch (day) {
            case 1: dayName = "Monday"; break;
            case 2: dayName = "Tuesday"; break;
            case 3: dayName = "Wednesday"; break;
            case 4: dayName = "Thursday"; break;
            case 5: dayName = "Friday"; break;
            case 6:
            case 7: dayName = "Weekend"; break;
            default: dayName = "Invalid day";
        }
        System.out.println("\n2. Day " + day + " is " + dayName);

        // 3. for loop - table of 7
        System.out.println("\n3. Table of 7:");
        for (int i = 1; i <= 10; i++) {
            System.out.println("7 x " + i + " = " + (7 * i));
        }

        // 4. while loop - sum of digits
        int number = 49352;
        int temp = number;
        int sum = 0;

        while (temp > 0) {
            sum += temp % 10;
            temp = temp / 10;
        }
        System.out.println("\n4. Sum of digits of " + number + " = " + sum);

        // 5. do-while - runs at least once even if condition is false
        int option = 0;
        do {
            System.out.println("\n5. Menu: 1.Balance 2.Deposit 0.Exit (selected " + option + ")");
        } while (option != 0);

        // 6. Prime numbers with continue and break
        System.out.print("\n6. Primes up to 30: ");
        for (int n = 2; n <= 50; n++) {

            if (n > 30) {
                break;                  // stop the loop completely
            }

            boolean isPrime = true;
            for (int d = 2; d * d <= n; d++) {
                if (n % d == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (!isPrime) {
                continue;               // skip printing
            }
            System.out.print(n + " ");
        }
        System.out.println();

        // 7. Nested loops - pyramid
        System.out.println("\n7. Pyramid:");
        int rows = 5;
        for (int i = 1; i <= rows; i++) {
            for (int s = 1; s <= rows - i; s++) {
                System.out.print(" ");
            }
            for (int st = 1; st <= 2 * i - 1; st++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
