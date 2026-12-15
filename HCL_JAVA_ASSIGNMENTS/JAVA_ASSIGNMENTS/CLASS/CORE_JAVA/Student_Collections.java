
/*
Topic: Collections Framework (List, Set, Map, Queue)

Scenario:
Manage the students of a training batch using
different collection classes.

Requirements:
1. ArrayList  - store students, add, get, remove.
2. HashSet / TreeSet - store unique city names.
3. HashMap   - store roll number -> student.
4. Queue (LinkedList / PriorityQueue) - doubt-clearing queue.
5. Comparable - sort students by roll number (natural order).
6. Comparator - sort students by CGPA (custom order).
7. Iterator   - safely remove students with CGPA below 7.

Concepts:
List, Set, Map, Queue, Comparable, Comparator, Iterator.
*/

import java.util.*;

class Student_Collections {

    // 5. Comparable - natural sorting by roll number
    static class Student implements Comparable<Student> {
        int roll;
        String name;
        double cgpa;
        String city;

        Student(int roll, String name, double cgpa, String city) {
            this.roll = roll;
            this.name = name;
            this.cgpa = cgpa;
            this.city = city;
        }

        @Override
        public int compareTo(Student other) {
            return Integer.compare(this.roll, other.roll);
        }

        @Override
        public String toString() {
            return roll + "-" + name + "(" + cgpa + ")";
        }
    }

    public static void main(String[] args) {

        // 1. ArrayList
        List<Student> batch = new ArrayList<>();
        batch.add(new Student(105, "Rahul", 8.2, "Guntur"));
        batch.add(new Student(101, "Priya", 9.1, "Vijayawada"));
        batch.add(new Student(103, "Arjun", 6.8, "Guntur"));
        batch.add(new Student(102, "Sneha", 7.5, "Hyderabad"));
        batch.add(new Student(104, "Kiran", 6.4, "Chennai"));

        System.out.println("1. List       : " + batch);
        System.out.println("   First      : " + batch.get(0));
        System.out.println("   Size       : " + batch.size());

        // 2. Set - duplicates are ignored
        Set<String> cities = new HashSet<>();
        for (Student s : batch) {
            cities.add(s.city);
        }
        System.out.println("\n2. HashSet    : " + cities);
        System.out.println("   TreeSet    : " + new TreeSet<>(cities));

        // 3. HashMap
        Map<Integer, Student> rollMap = new HashMap<>();
        for (Student s : batch) {
            rollMap.put(s.roll, s);
        }
        System.out.println("\n3. Roll 103   : " + rollMap.get(103));
        System.out.println("   Has 110?   : " + rollMap.containsKey(110));
        for (Map.Entry<Integer, Student> e : rollMap.entrySet()) {
            System.out.println("   " + e.getKey() + " => " + e.getValue().name);
        }

        // 4. Queue - FIFO
        Queue<String> doubtQueue = new LinkedList<>();
        doubtQueue.offer("Rahul");
        doubtQueue.offer("Sneha");
        doubtQueue.offer("Kiran");
        System.out.println("\n4. Next doubt : " + doubtQueue.peek());
        System.out.println("   Served     : " + doubtQueue.poll());
        System.out.println("   Remaining  : " + doubtQueue);

        PriorityQueue<Integer> marksQueue = new PriorityQueue<>(Arrays.asList(67, 45, 89, 12));
        System.out.println("   Lowest mark (PriorityQueue) : " + marksQueue.poll());

        // 5. Comparable sort
        Collections.sort(batch);
        System.out.println("\n5. By roll    : " + batch);

        // 6. Comparator sort - highest CGPA first
        batch.sort(new Comparator<Student>() {
            @Override
            public int compare(Student a, Student b) {
                return Double.compare(b.cgpa, a.cgpa);
            }
        });
        System.out.println("6. By CGPA    : " + batch);

        // 7. Iterator remove (avoids ConcurrentModificationException)
        Iterator<Student> it = batch.iterator();
        while (it.hasNext()) {
            Student s = it.next();
            if (s.cgpa < 7) {
                it.remove();
            }
        }
        System.out.println("\n7. CGPA >= 7  : " + batch);
    }
}
