
/*
Topic: Unmodifiable Map (Java 9 / Java 10)

Scenario:
A college canteen has a fixed price list. Store it in a map
that cannot be changed during the day.

Requirements:
1. Create a small fixed map using Map.of() (up to 10 pairs).
2. Create a bigger map using Map.ofEntries() and Map.entry().
3. Try put(), remove() and replace() and catch the exception.
4. Show that duplicate keys and null keys/values are not allowed.
5. Use Map.copyOf() to freeze a HashMap.
6. Read the map: get(), getOrDefault(), containsKey(),
   and iterate the entries in sorted order.
*/

import java.util.*;

class Immutable_Map {

    public static void main(String[] args) {

        // 1. Map.of
        Map<String, Integer> snacks = Map.of(
            "Samosa", 15,
            "Puff", 20,
            "Tea", 10
        );
        System.out.println("1. Snacks: " + new TreeMap<>(snacks));

        // 2. Map.ofEntries
        Map<String, Integer> meals = Map.ofEntries(
            Map.entry("Veg Biryani", 90),
            Map.entry("Chicken Biryani", 140),
            Map.entry("Meals", 70),
            Map.entry("Fried Rice", 80),
            Map.entry("Noodles", 75)
        );
        System.out.println("2. Meals : " + new TreeMap<>(meals));

        // 3. Changing is not allowed
        System.out.println("\n3. Trying to change the price list:");
        try {
            snacks.put("Coffee", 15);
        } catch (UnsupportedOperationException e) {
            System.out.println("   put()     -> UnsupportedOperationException");
        }
        try {
            meals.remove("Meals");
        } catch (UnsupportedOperationException e) {
            System.out.println("   remove()  -> UnsupportedOperationException");
        }
        try {
            meals.replace("Meals", 60);
        } catch (UnsupportedOperationException e) {
            System.out.println("   replace() -> UnsupportedOperationException");
        }

        // 4. Duplicates and nulls
        System.out.println("\n4. Rules:");
        try {
            Map.of("Tea", 10, "Tea", 12);
        } catch (IllegalArgumentException e) {
            System.out.println("   Duplicate key -> " + e.getMessage());
        }
        try {
            Map.of("Juice", null);
        } catch (NullPointerException e) {
            System.out.println("   Null value    -> NullPointerException");
        }

        // 5. Map.copyOf
        Map<String, Integer> todaySpecial = new HashMap<>();
        todaySpecial.put("Paneer Roll", 60);
        Map<String, Integer> frozen = Map.copyOf(todaySpecial);
        todaySpecial.put("Egg Roll", 50);
        System.out.println("\n5. HashMap now : " + todaySpecial);
        System.out.println("   Frozen copy  : " + frozen);

        // 6. Reading
        System.out.println("\n6. Price of Tea      : " + snacks.get("Tea"));
        System.out.println("   Price of Coffee   : " + snacks.getOrDefault("Coffee", -1) + " (not available)");
        System.out.println("   Has Meals?        : " + meals.containsKey("Meals"));

        System.out.println("   Meals under Rs.80:");
        new TreeMap<>(meals).forEach((item, price) -> {
            if (price < 80) {
                System.out.println("     " + item + " - Rs." + price);
            }
        });
    }
}
