
/*
Topic: JDK, JRE and JVM

Scenario:
Before starting the training, every student must check
the Java setup installed on their laptop.

Requirements:
1. Print the Java version and vendor details.
2. Print the operating system details.
3. Print how much memory the JVM is using.
4. Print the number of processors available to the JVM.

Theory (short notes):
JDK = JRE + development tools (javac, javadoc, jar, jdb)
JRE = JVM + core libraries needed to RUN a program
JVM = runs the bytecode (.class file) line by line
      using the Interpreter and the JIT compiler.

Flow:
Day_1.java --(javac)--> Day_1.class --(java)--> JVM --> Output
*/

class Java_Platform_Info {
    public static void main(String[] args) {

        // 1. Java version and vendor
        System.out.println("Java Version : " + System.getProperty("java.version"));
        System.out.println("Java Vendor  : " + System.getProperty("java.vendor"));
        System.out.println("Java Home    : " + System.getProperty("java.home"));
        System.out.println("JVM Name     : " + System.getProperty("java.vm.name"));

        // 2. Operating system details
        System.out.println("\nOS Name      : " + System.getProperty("os.name"));
        System.out.println("OS Version   : " + System.getProperty("os.version"));

        // 3. JVM memory (values are in bytes, converting to MB)
        Runtime rt = Runtime.getRuntime();
        long mb = 1024 * 1024;

        System.out.println("\nMax Memory   : " + rt.maxMemory() / mb + " MB");
        System.out.println("Total Memory : " + rt.totalMemory() / mb + " MB");
        System.out.println("Free Memory  : " + rt.freeMemory() / mb + " MB");
        System.out.println("Used Memory  : "
                + (rt.totalMemory() - rt.freeMemory()) / mb + " MB");

        // 4. Processors
        System.out.println("\nProcessors   : " + rt.availableProcessors());
    }
}
