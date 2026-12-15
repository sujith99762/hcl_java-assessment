
/*
Topic: Stack, Heap and Garbage Collection

Requirements:
1. Show that local primitive variables live in the Stack
   (changing a copy does not change the original).
2. Show that objects live in the Heap and references are
   copied (changing through one reference is visible
   through the other).
3. Make an object eligible for Garbage Collection
   (set reference to null).
4. Compare String vs StringBuilder when joining text
   in a loop (String creates many objects).
5. Show the String Constant Pool using == and equals().

Notes:
Stack -> method calls, local variables, references (per thread)
Heap  -> all objects, shared by all threads, cleaned by GC
GC    -> removes objects that have no reference pointing to them
*/

class Memory_Management_Demo {

    static class Wallet {
        int amount;

        Wallet(int amount) {
            this.amount = amount;
        }
    }

    static void changePrimitive(int value) {
        value = value + 100;        // only the copy in this stack frame changes
    }

    static void changeObject(Wallet w) {
        w.amount = w.amount + 100;  // same heap object is changed
    }

    public static void main(String[] args) {

        // 1. Stack
        int coins = 50;
        changePrimitive(coins);
        System.out.println("1. Primitive after method call : " + coins);

        // 2. Heap
        Wallet w1 = new Wallet(500);
        Wallet w2 = w1;                 // both references point to one object
        changeObject(w2);
        System.out.println("2. w1.amount after change via w2 : " + w1.amount);
        System.out.println("   Same object? " + (w1 == w2));

        // 3. Eligible for GC
        Wallet temp = new Wallet(999);
        temp = null;                    // no reference -> eligible for GC
        System.gc();                    // only a request, JVM decides
        System.out.println("\n3. temp set to null, GC requested");

        // 4. String vs StringBuilder
        long start = System.nanoTime();
        String s = "";
        for (int i = 0; i < 5000; i++) {
            s = s + i;                  // new String object each time
        }
        long stringTime = System.nanoTime() - start;

        start = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 5000; i++) {
            sb.append(i);               // same object is modified
        }
        long builderTime = System.nanoTime() - start;

        System.out.println("\n4. String time        : " + stringTime / 1000 + " microseconds");
        System.out.println("   StringBuilder time : " + builderTime / 1000 + " microseconds");
        System.out.println("   Same result? " + s.equals(sb.toString()));

        // 5. String pool
        String a = "SRM";
        String b = "SRM";
        String c = new String("SRM");
        System.out.println("\n5. a == b      : " + (a == b));
        System.out.println("   a == c      : " + (a == c));
        System.out.println("   a.equals(c) : " + a.equals(c));
        System.out.println("   a == c.intern() : " + (a == c.intern()));
    }
}
