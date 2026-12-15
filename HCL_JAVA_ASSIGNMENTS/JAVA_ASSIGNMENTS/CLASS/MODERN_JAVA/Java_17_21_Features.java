
/*
Topic: Modern Java Syntax (Java 10 to Java 21)

Scenario:
A payment app supports UPI, Card and Cash payments.
Write the program using the new Java features.

Requirements:
1. var  - local variable type inference (Java 10).
2. Switch expression with arrow and yield (Java 14).
3. Text block for a multi-line receipt (Java 15).
4. record for an immutable Customer (Java 16).
5. sealed interface Payment that permits only
   Upi, Card and Cash (Java 17).
6. Pattern matching for instanceof (Java 16).
7. Pattern matching in switch with record patterns
   and guards using "when" (Java 21).

Run with JDK 21:
javac Java_17_21_Features.java
java Java_17_21_Features
*/

import java.util.*;

class Java_17_21_Features {

    // 4. Record - constructor, getters, equals, hashCode, toString are auto-generated
    record Customer(String name, String phone) {
        Customer {
            if (phone.length() != 10) {
                throw new IllegalArgumentException("Phone must have 10 digits");
            }
        }

        String maskedPhone() {
            return "XXXXXX" + phone.substring(6);
        }
    }

    // 5. Sealed interface and its permitted records
    sealed interface Payment permits Upi, Card, Cash { }

    record Upi(String upiId, double amount) implements Payment { }
    record Card(String cardType, double amount) implements Payment { }
    record Cash(double amount) implements Payment { }

    // 7. Pattern matching switch (Java 21)
    static String describe(Payment p) {
        return switch (p) {
            case Upi(String id, double amt) when amt > 10000 ->
                "Large UPI payment of Rs." + amt + " from " + id + " (OTP needed)";
            case Upi(String id, double amt) ->
                "UPI payment of Rs." + amt + " from " + id;
            case Card(String type, double amt) ->
                type + " card payment of Rs." + amt;
            case Cash(double amt) ->
                "Cash payment of Rs." + amt;
        };
    }

    public static void main(String[] args) {

        // 1. var
        var customer = new Customer("Shakeel", "9876543210");
        var payments = new ArrayList<Payment>();
        System.out.println("1. Customer: " + customer);
        System.out.println("   Masked phone: " + customer.maskedPhone());

        payments.add(new Upi("shakeel@upi", 1250));
        payments.add(new Card("Debit", 4200));
        payments.add(new Cash(300));
        payments.add(new Upi("shakeel@upi", 15000));

        // 2. Switch expression
        int dayNo = 6;
        String dayType = switch (dayNo) {
            case 1, 2, 3, 4, 5 -> "Weekday";
            case 6, 7 -> {
                String msg = "Weekend";
                yield msg + " (cashback offer)";
            }
            default -> "Invalid";
        };
        System.out.println("\n2. Day " + dayNo + " : " + dayType);

        // 3. Text block
        String receipt = """
                ----------------------------
                     PAYMENT RECEIPT
                ----------------------------
                Name   : %s
                Status : SUCCESS
                ----------------------------
                """.formatted(customer.name());
        System.out.println("\n3. Text block:\n" + receipt);

        // 6. instanceof pattern matching
        Object obj = payments.get(1);
        if (obj instanceof Card c && c.amount() > 1000) {
            System.out.println("6. Card used: " + c.cardType() + " (no cast needed)");
        }

        // 7.
        System.out.println("\n7. Payment details:");
        for (Payment p : payments) {
            System.out.println("   " + describe(p));
        }

        // Record validation
        try {
            new Customer("Test", "12345");
        } catch (IllegalArgumentException e) {
            System.out.println("\nRecord validation: " + e.getMessage());
        }
    }
}
