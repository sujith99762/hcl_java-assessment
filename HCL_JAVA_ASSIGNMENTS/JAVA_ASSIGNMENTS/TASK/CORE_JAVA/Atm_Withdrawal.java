
/*
Question: Exception Handling

Scenario:
Build a simple ATM program that handles all the errors
that can happen while withdrawing money.

Requirements:
1. Create a checked custom exception InsufficientBalanceException.
2. Create an unchecked custom exception InvalidAmountException.
3. withdraw() must declare the checked exception using throws
   and raise errors using throw.
4. Handle ArithmeticException, ArrayIndexOutOfBoundsException
   and NumberFormatException using multiple catch blocks.
5. Use finally to print the "Thank you" message.
6. Use multi-catch ( | ) in one place.

Concepts:
try, catch, finally, throw, throws,
checked vs unchecked exceptions, custom exceptions.
*/

class Atm_Withdrawal {

    // 1. Checked exception (extends Exception)
    static class InsufficientBalanceException extends Exception {
        InsufficientBalanceException(String message) {
            super(message);
        }
    }

    // 2. Unchecked exception (extends RuntimeException)
    static class InvalidAmountException extends RuntimeException {
        InvalidAmountException(String message) {
            super(message);
        }
    }

    static double balance = 10000;

    // 3. throws + throw
    static void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0 || amount % 100 != 0) {
            throw new InvalidAmountException("Amount must be positive and in multiples of 100");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Balance is only Rs." + balance);
        }
        balance -= amount;
        System.out.println("Withdrawn Rs." + amount + ", Remaining Rs." + balance);
    }

    public static void main(String[] args) {

        double[] requests = {2500, 450, 20000};

        for (double amount : requests) {
            try {
                withdraw(amount);
            } catch (InsufficientBalanceException e) {
                System.out.println("Checked Exception   : " + e.getMessage());
            } catch (InvalidAmountException e) {
                System.out.println("Unchecked Exception : " + e.getMessage());
            } finally {
                // 5. Always runs
                System.out.println("Thank you for using the ATM\n");
            }
        }

        // 4. Built-in exceptions with multiple catch blocks
        try {
            int[] notes = {500, 200, 100};
            System.out.println(notes[3]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array error   : " + e.getMessage());
        }

        try {
            int customers = 0;
            System.out.println(5000 / customers);
        } catch (ArithmeticException e) {
            System.out.println("Maths error   : " + e.getMessage());
        }

        // 6. Multi-catch
        String[] pinInputs = {"12a4", null};
        for (String pin : pinInputs) {
            try {
                System.out.println(pin.length());
                Integer.parseInt(pin);
            } catch (NumberFormatException | NullPointerException e) {
                System.out.println("PIN error     : " + e.getClass().getSimpleName());
            }
        }
    }
}
