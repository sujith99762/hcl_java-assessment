
/*
Question: Optional and Date-Time API

Scenario:
The exam cell keeps the hall-ticket numbers of students.
Some students have not yet received a hall ticket.
The cell also prepares the exam timetable.

Part A - Optional:
1. Search a student's hall ticket and return Optional<String>.
2. Use isPresent(), ifPresent(), orElse(), orElseGet(),
   orElseThrow(), map() and filter().

Part B - Date and Time (java.time):
3. Print today's date, current time and date-time.
4. Create the exam date and find the days left (ChronoUnit).
5. Add / subtract days, weeks and months.
6. Find the age of a student using Period.
7. Format and parse dates with DateTimeFormatter.
8. Check leap year and the day of week.
*/

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

class Exam_Schedule_Optional_Date {

    static Map<String, String> hallTickets = new HashMap<>();

    static Optional<String> findHallTicket(String name) {
        return Optional.ofNullable(hallTickets.get(name));
    }

    public static void main(String[] args) {

        hallTickets.put("Rahul", "HT2026CSE101");
        hallTickets.put("Priya", "HT2026ECE207");

        // ---------- Part A : Optional ----------
        System.out.println("PART A - Optional");

        Optional<String> rahul = findHallTicket("Rahul");
        Optional<String> arjun = findHallTicket("Arjun");

        System.out.println("1. Rahul present? " + rahul.isPresent());
        System.out.println("   Arjun empty?   " + arjun.isEmpty());

        rahul.ifPresent(t -> System.out.println("2. ifPresent      : " + t));
        System.out.println("   orElse         : " + arjun.orElse("NOT ISSUED"));
        System.out.println("   orElseGet      : " + arjun.orElseGet(() -> "Contact exam cell"));
        System.out.println("   map(length)    : " + rahul.map(String::length).orElse(0));
        System.out.println("   filter(CSE)    : " + rahul.filter(t -> t.contains("CSE")).isPresent());

        try {
            arjun.orElseThrow(() -> new NoSuchElementException("No hall ticket for Arjun"));
        } catch (NoSuchElementException e) {
            System.out.println("   orElseThrow    : " + e.getMessage());
        }

        // ---------- Part B : Date and Time ----------
        System.out.println("\nPART B - Date & Time");

        // 3.
        LocalDate today = LocalDate.now();
        System.out.println("3. Today      : " + today);
        System.out.println("   Now time   : " + LocalTime.now().withNano(0));
        System.out.println("   Date-time  : " + LocalDateTime.now().withNano(0));

        // 4.
        LocalDate examDate = LocalDate.of(2027, Month.JANUARY, 18);
        long daysLeft = ChronoUnit.DAYS.between(today, examDate);
        System.out.println("\n4. Exam date  : " + examDate + " (" + daysLeft + " days from today)");
        System.out.println("   Exam over? " + today.isAfter(examDate));

        // 5.
        System.out.println("\n5. Results (exam + 3 weeks)  : " + examDate.plusWeeks(3));
        System.out.println("   Revision start (- 10 days)  : " + examDate.minusDays(10));
        System.out.println("   Next semester (+ 1 month)   : " + examDate.plusMonths(1));

        // 6.
        LocalDate dob = LocalDate.of(2005, 8, 21);
        Period age = Period.between(dob, today);
        System.out.println("\n6. Age: " + age.getYears() + " years "
                + age.getMonths() + " months " + age.getDays() + " days");

        // 7.
        DateTimeFormatter indian = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        DateTimeFormatter pretty = DateTimeFormatter.ofPattern("EEEE, dd MMM yyyy");
        System.out.println("\n7. Formatted : " + examDate.format(indian));
        System.out.println("   Pretty    : " + examDate.format(pretty));
        LocalDate parsed = LocalDate.parse("25-12-2026", indian);
        System.out.println("   Parsed    : " + parsed);

        LocalTime examStart = LocalTime.of(9, 30);
        Duration examLength = Duration.ofHours(3);
        System.out.println("   Exam time : " + examStart + " to " + examStart.plus(examLength));

        // 8.
        System.out.println("\n8. 2028 leap year? " + Year.isLeap(2028));
        System.out.println("   Exam day       : " + examDate.getDayOfWeek());
    }
}
