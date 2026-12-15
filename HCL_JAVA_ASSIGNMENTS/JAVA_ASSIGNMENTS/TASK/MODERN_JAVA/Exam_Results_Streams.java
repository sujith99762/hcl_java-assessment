
/*
Question: Stream API Practice - Exam Results

Scenario:
The exam cell has the results of students from different
branches. Use the Stream API to prepare reports.

Requirements:
1. Print the names of students who scored more than 75.
2. Convert all names to uppercase (map).
3. Print the top 3 scorers (sorted + limit).
4. Skip the first 2 records and print the rest (skip).
5. Print unique branches (distinct).
6. Check: anyMatch / allMatch / noneMatch on marks.
7. Find the first student from ECE (findFirst + Optional).
8. Total and average marks using mapToInt.
9. Group students by branch and count them.
10. Partition students into pass (>= 40) and fail.
11. Join all names into a single String.
12. Use reduce() to find the highest mark.
13. Use flatMap to list all skills of all students.
14. Compare a sequential stream with a parallel stream.

Concepts:
Intermediate operations, terminal operations, Collectors.
*/

import java.util.*;
import java.util.stream.*;

class Exam_Results_Streams {

    static class Result {
        String name;
        String branch;
        int marks;
        List<String> skills;

        Result(String name, String branch, int marks, List<String> skills) {
            this.name = name;
            this.branch = branch;
            this.marks = marks;
            this.skills = skills;
        }

        String getName() { return name; }
        String getBranch() { return branch; }
        int getMarks() { return marks; }
        List<String> getSkills() { return skills; }

        public String toString() {
            return name + "(" + branch + ", " + marks + ")";
        }
    }

    public static void main(String[] args) {

        List<Result> results = Arrays.asList(
            new Result("Rahul", "CSE", 88, Arrays.asList("Java", "SQL")),
            new Result("Priya", "ECE", 72, Arrays.asList("C", "Verilog")),
            new Result("Arjun", "CSE", 35, Arrays.asList("Python")),
            new Result("Sneha", "EEE", 91, Arrays.asList("MATLAB", "Python")),
            new Result("Kiran", "ECE", 64, Arrays.asList("C", "Embedded")),
            new Result("Divya", "CSE", 79, Arrays.asList("Java", "React"))
        );

        // 1. filter
        System.out.println("1. Scored > 75:");
        results.stream()
            .filter(r -> r.marks > 75)
            .map(Result::getName)
            .forEach(n -> System.out.println("   " + n));

        // 2. map
        List<String> upperNames = results.stream()
            .map(r -> r.name.toUpperCase())
            .collect(Collectors.toList());
        System.out.println("\n2. Uppercase: " + upperNames);

        // 3. sorted + limit
        System.out.println("\n3. Top 3:");
        results.stream()
            .sorted(Comparator.comparingInt(Result::getMarks).reversed())
            .limit(3)
            .forEach(r -> System.out.println("   " + r));

        // 4. skip
        System.out.println("\n4. After skipping 2: "
            + results.stream().skip(2).collect(Collectors.toList()));

        // 5. distinct
        System.out.println("\n5. Branches: "
            + results.stream().map(Result::getBranch).distinct().collect(Collectors.toList()));

        // 6. match operations
        System.out.println("\n6. Anyone above 90?  " + results.stream().anyMatch(r -> r.marks > 90));
        System.out.println("   Everyone passed?   " + results.stream().allMatch(r -> r.marks >= 40));
        System.out.println("   Nobody scored 100? " + results.stream().noneMatch(r -> r.marks == 100));

        // 7. findFirst
        Optional<Result> firstEce = results.stream()
            .filter(r -> r.branch.equals("ECE"))
            .findFirst();
        System.out.println("\n7. First ECE student: " + firstEce.map(Result::getName).orElse("None"));

        // 8. sum and average
        int total = results.stream().mapToInt(Result::getMarks).sum();
        double avg = results.stream().mapToInt(Result::getMarks).average().orElse(0);
        System.out.println("\n8. Total: " + total + ", Average: " + String.format("%.2f", avg));

        // 9. groupingBy + counting
        Map<String, Long> countByBranch = results.stream()
            .collect(Collectors.groupingBy(Result::getBranch, TreeMap::new, Collectors.counting()));
        System.out.println("\n9. Count by branch: " + countByBranch);

        Map<String, Double> avgByBranch = results.stream()
            .collect(Collectors.groupingBy(Result::getBranch, TreeMap::new,
                     Collectors.averagingInt(Result::getMarks)));
        System.out.println("   Average by branch: " + avgByBranch);

        // 10. partitioningBy
        Map<Boolean, List<String>> passFail = results.stream()
            .collect(Collectors.partitioningBy(r -> r.marks >= 40,
                     Collectors.mapping(Result::getName, Collectors.toList())));
        System.out.println("\n10. Passed: " + passFail.get(true));
        System.out.println("    Failed: " + passFail.get(false));

        // 11. joining
        String names = results.stream()
            .map(Result::getName)
            .collect(Collectors.joining(", ", "[", "]"));
        System.out.println("\n11. Names: " + names);

        // 12. reduce
        int highest = results.stream()
            .map(Result::getMarks)
            .reduce(0, Integer::max);
        System.out.println("\n12. Highest mark (reduce): " + highest);

        // 13. flatMap
        Set<String> allSkills = results.stream()
            .flatMap(r -> r.getSkills().stream())
            .collect(Collectors.toCollection(TreeSet::new));
        System.out.println("\n13. All skills: " + allSkills);

        // 14. sequential vs parallel
        long start = System.currentTimeMillis();
        long seqSum = LongStream.rangeClosed(1, 20_000_000).sum();
        long seqTime = System.currentTimeMillis() - start;

        start = System.currentTimeMillis();
        long parSum = LongStream.rangeClosed(1, 20_000_000).parallel().sum();
        long parTime = System.currentTimeMillis() - start;

        System.out.println("\n14. Sequential sum = " + seqSum + " in " + seqTime + " ms");
        System.out.println("    Parallel sum   = " + parSum + " in " + parTime + " ms");
    }
}
