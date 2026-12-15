
/*
Question: Shopping Application Using Lambda Expressions

Write a Java program using Functional Interfaces and
Lambda Expressions to perform the following operations:

1. Display a shopping welcome message (no parameters).

2. Calculate 18% GST on a product price (one parameter).

3. Calculate the total bill using price and quantity
   (multiple parameters).

4. Calculate a 10% discount (single expression).

5. Calculate the final payable amount after applying
   a 10% discount (multiple statements).

Instructions:
1. Create appropriate Functional Interfaces.
2. Use Lambda Expressions for all five operations.
3. Execute the program and display the results.
*/

import java.util.function.*;

class Day_2 {
    public static void main(String[] args) {

        // 1. Welcome Message
        Runnable welcome = () ->
            System.out.println("Welcome to Shopping Application!");

        welcome.run();

        // 2. Calculate 18% GST per item.
        Function<Double, Double> gst =
            price -> price * 0.18;

        double price = 1000.0;

        System.out.println("Product Price: " + price);
        System.out.printf("18%% GST per item: %.2f%n", gst.apply(price));

        // 3. Calculate Total Bill
        BiFunction<Double, Integer, Double> bill =
            (p, q) -> p * q;

        int quantity = 2;

        double subtotal = bill.apply(price, quantity);

        System.out.println("Quantity: " + quantity);
        System.out.printf("Subtotal: %.2f%n", subtotal);

        double tax = subtotal * 0.18;
        double totalWithTax = subtotal + tax;
        System.out.printf("GST on subtotal: %.2f%n", tax);
        System.out.printf("Total including GST: %.2f%n", totalWithTax);

        // 4. Calculate 10% Discount
        Function<Double, Double> discount =
            amount -> amount * 0.10;

        System.out.printf("10%% Discount: %.2f%n", discount.apply(totalWithTax));

        // 5. Final Payable Amount
        Function<Double, Double> payable = amount -> amount - discount.apply(amount);

        System.out.printf("Final Payable Amount: %.2f%n", payable.apply(totalWithTax));
    }
}
