
/*
Topic: Lambdas and Built-in Functional Interfaces

Scenario:
A placement cell is processing the names and salaries of
students placed in different companies.

Requirements:
1. Predicate  - check if the package is above 6 LPA.
2. Function   - convert the package (LPA) to monthly salary.
3. Consumer   - print a congratulation message.
4. Supplier   - generate a random interview slot number.
5. BiFunction - calculate the hike between two packages.
6. UnaryOperator / BinaryOperator - format names and find max.
7. Chain Predicates using and(), or(), negate()
   and Functions using andThen().
8. Method references - static, instance and constructor.

Concepts:
java.util.function package, lambda, method reference.
*/

import java.util.*;
import java.util.function.*;

class Functional_Interfaces_Demo {

    static boolean isMetroCity(String city) {
        return city.equals("Hyderabad") || city.equals("Bangalore") || city.equals("Chennai");
    }

    public static void main(String[] args) {

        // 1. Predicate
        Predicate<Double> highPackage = lpa -> lpa > 6;
        System.out.println("1. 7.5 LPA high? " + highPackage.test(7.5));
        System.out.println("   4.0 LPA high? " + highPackage.test(4.0));

        // 2. Function
        Function<Double, Double> monthly = lpa -> (lpa * 100000) / 12;
        System.out.println("\n2. 9 LPA monthly = Rs." + monthly.apply(9.0));

        // 3. Consumer
        Consumer<String> congrats = name -> System.out.println("   Congratulations " + name + "!");
        System.out.println("\n3.");
        congrats.accept("Priya");

        // 4. Supplier
        Supplier<Integer> slot = () -> new Random().nextInt(50) + 1;
        System.out.println("\n4. Interview slot: " + slot.get());

        // 5. BiFunction
        BiFunction<Double, Double, Double> hikePercent =
            (oldPkg, newPkg) -> ((newPkg - oldPkg) / oldPkg) * 100;
        System.out.println("\n5. Hike from 4 to 6 LPA: " + hikePercent.apply(4.0, 6.0) + "%");

        // 6. UnaryOperator and BinaryOperator
        UnaryOperator<String> upper = s -> s.trim().toUpperCase();
        BinaryOperator<Double> maxPkg = (a, b) -> a > b ? a : b;
        System.out.println("\n6. " + upper.apply("  kiran kumar "));
        System.out.println("   Max of 5.5 and 8.2 = " + maxPkg.apply(5.5, 8.2));

        // 7. Chaining
        Predicate<Double> belowTen = lpa -> lpa < 10;
        Predicate<Double> midRange = highPackage.and(belowTen);
        System.out.println("\n7. 8 LPA in 6-10 range?  " + midRange.test(8.0));
        System.out.println("   12 LPA in 6-10 range? " + midRange.test(12.0));
        System.out.println("   3 LPA NOT high?       " + highPackage.negate().test(3.0));
        System.out.println("   12 LPA high or <10?   " + highPackage.or(belowTen).test(12.0));

        Function<Double, String> label = amt -> "Rs." + Math.round(amt) + " per month";
        System.out.println("   andThen(): " + monthly.andThen(label).apply(12.0));

        // 8. Method references
        List<String> cities = Arrays.asList("Guntur", "Hyderabad", "Chennai", "Nellore");

        Predicate<String> metro = Functional_Interfaces_Demo::isMetroCity;     // static
        System.out.println("\n8. Metro cities:");
        cities.stream().filter(metro).forEach(System.out::println);           // instance (out)

        Function<String, Integer> length = String::length;                    // instance of arbitrary object
        System.out.println("   Length of Guntur: " + length.apply("Guntur"));

        Supplier<List<String>> listMaker = ArrayList::new;                    // constructor
        List<String> placed = listMaker.get();
        placed.add("Rahul");
        System.out.println("   New list: " + placed);
    }
}
