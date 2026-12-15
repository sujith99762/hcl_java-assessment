
/*
Topic: Unmodifiable List and Set (Java 9 / Java 10)

Scenario:
The list of subjects and the set of lab days for a semester
are fixed and should never be changed by mistake.

Requirements:
1. Create an unmodifiable list using List.of().
2. Create an unmodifiable set using Set.of().
3. Try to add / remove / set an element and catch
   UnsupportedOperationException.
4. Show that List.of() and Set.of() do not allow null,
   and Set.of() does not allow duplicates.
5. Use List.copyOf() / Set.copyOf() to take a read-only
   snapshot of a normal ArrayList.
6. Show the difference between Collections.unmodifiableList()
   (a VIEW - changes in the original are visible)
   and List.copyOf() (a COPY - not affected).
*/

import java.util.*;

class Immutable_List_Set {

    static void tryAction(String label, Runnable action) {
        try {
            action.run();
            System.out.println("   " + label + " -> allowed");
        } catch (UnsupportedOperationException e) {
            System.out.println("   " + label + " -> UnsupportedOperationException");
        } catch (NullPointerException e) {
            System.out.println("   " + label + " -> NullPointerException");
        } catch (IllegalArgumentException e) {
            System.out.println("   " + label + " -> IllegalArgumentException (" + e.getMessage() + ")");
        }
    }

    public static void main(String[] args) {

        // 1. List.of
        List<String> subjects = List.of("Java", "DBMS", "Computer Networks", "Edge Computing");
        System.out.println("1. Subjects : " + subjects);

        // 2. Set.of
        Set<String> labDays = Set.of("Mon", "Wed", "Fri");
        System.out.println("2. Lab days : " + labDays + " (order not fixed)");

        // 3. Modification attempts
        System.out.println("\n3. Trying to change:");
        tryAction("subjects.add()", () -> subjects.add("Maths"));
        tryAction("subjects.remove()", () -> subjects.remove(0));
        tryAction("subjects.set()", () -> subjects.set(0, "Python"));
        tryAction("labDays.add()", () -> labDays.add("Sat"));

        // 4. Null and duplicate rules
        System.out.println("\n4. Null / duplicate rules:");
        tryAction("List.of(null)", () -> List.of("A", null));
        tryAction("Set.of(duplicate)", () -> Set.of("Mon", "Mon"));
        tryAction("subjects.contains(null)", () -> subjects.contains(null));

        // 5. copyOf
        List<String> registered = new ArrayList<>(List.of("Rahul", "Priya"));
        List<String> snapshot = List.copyOf(registered);
        Set<String> uniqueSnapshot = Set.copyOf(List.of("Rahul", "Rahul", "Kiran"));
        System.out.println("\n5. Snapshot list : " + snapshot);
        System.out.println("   Snapshot set  : " + uniqueSnapshot + " (duplicates removed)");

        // 6. View vs Copy
        List<String> view = Collections.unmodifiableList(registered);
        registered.add("Sneha");
        System.out.println("\n6. Original after add : " + registered);
        System.out.println("   unmodifiableList   : " + view + "  <- sees the change");
        System.out.println("   List.copyOf        : " + snapshot + "  <- does not");
    }
}
