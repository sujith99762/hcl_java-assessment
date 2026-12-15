
/*
Topic: Generics and Try-With-Resources

Requirements:
1. Create a generic class Box<T> that can store any type.
2. Create a generic method to print any array.
3. Create a bounded generic method <T extends Number>
   to find the average of numbers.
4. Use wildcards:
      ? (unbounded), ? extends (upper bound), ? super (lower bound).
5. Create a DatabaseConnection class that implements
   AutoCloseable and use it in try-with-resources so that
   close() is called automatically.

Concepts:
Generics, type parameter, bounded types, wildcards,
AutoCloseable, try-with-resources.
*/

import java.util.*;

class Generic_Box_Demo {

    // 1. Generic class
    static class Box<T> {
        private T item;

        void put(T item) {
            this.item = item;
        }

        T take() {
            return item;
        }
    }

    // 2. Generic method
    static <T> void printArray(T[] arr) {
        for (T x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    // 3. Bounded type
    static <T extends Number> double average(List<T> nums) {
        double sum = 0;
        for (T n : nums) {
            sum += n.doubleValue();
        }
        return nums.isEmpty() ? 0 : sum / nums.size();
    }

    // 4. Wildcards
    static void showAll(List<?> list) {
        System.out.println("   Items: " + list);
    }

    static double total(List<? extends Number> list) {
        double t = 0;
        for (Number n : list) {
            t += n.doubleValue();
        }
        return t;
    }

    static void addRollNumbers(List<? super Integer> list) {
        list.add(101);
        list.add(102);
    }

    // 5. AutoCloseable resource
    static class DatabaseConnection implements AutoCloseable {
        private String dbName;

        DatabaseConnection(String dbName) {
            this.dbName = dbName;
            System.out.println("   Connected to " + dbName);
        }

        void runQuery(String q) {
            System.out.println("   Running: " + q);
        }

        @Override
        public void close() {
            System.out.println("   Connection to " + dbName + " closed");
        }
    }

    public static void main(String[] args) {

        // 1.
        Box<String> nameBox = new Box<>();
        nameBox.put("Laptop Bag");
        Box<Integer> countBox = new Box<>();
        countBox.put(25);
        System.out.println("1. String box  : " + nameBox.take());
        System.out.println("   Integer box : " + (countBox.take() + 5));

        // 2.
        System.out.print("\n2. ");
        printArray(new String[]{"Java", "SQL", "Git"});
        System.out.print("   ");
        printArray(new Integer[]{10, 20, 30});

        // 3.
        System.out.println("\n3. Average int    : " + average(Arrays.asList(70, 80, 90)));
        System.out.println("   Average double : " + average(Arrays.asList(7.5, 8.5)));

        // 4.
        System.out.println("\n4. Wildcards");
        showAll(Arrays.asList("A", 1, 2.5));
        System.out.println("   Total (? extends Number): " + total(Arrays.asList(1.5, 2.5, 3)));
        List<Number> rolls = new ArrayList<>();
        addRollNumbers(rolls);
        System.out.println("   After ? super Integer   : " + rolls);

        // 5. try-with-resources
        System.out.println("\n5. Try-with-resources");
        try (DatabaseConnection con = new DatabaseConnection("college_db")) {
            con.runQuery("SELECT * FROM students");
            throw new IllegalStateException("Query timeout");
        } catch (IllegalStateException e) {
            System.out.println("   Caught: " + e.getMessage() + " (close() already ran)");
        }
    }
}
