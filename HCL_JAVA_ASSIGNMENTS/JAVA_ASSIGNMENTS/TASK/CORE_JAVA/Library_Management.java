
/*
Question: Mini Project - Library Management System

Scenario:
A college library wants a small console program to
manage books and issue them to students.

Requirements:
1. Book class with id, title, author, copies (encapsulation).
2. Library class that stores books in a HashMap.
3. addBook()   - throw DuplicateBookException if id exists.
4. issueBook() - throw BookNotAvailableException if no copies left,
                 and store which student took which book.
5. returnBook() - increase copies again.
6. Show the available books sorted by title.
7. Use a menu (switch) inside a loop to run the operations.

Concepts covered:
classes, constructors, collections, custom exceptions,
loops, switch, comparator.
*/

import java.util.*;

class Library_Management {

    static class DuplicateBookException extends Exception {
        DuplicateBookException(String msg) {
            super(msg);
        }
    }

    static class BookNotAvailableException extends Exception {
        BookNotAvailableException(String msg) {
            super(msg);
        }
    }

    // 1. Book
    static class Book {
        private int id;
        private String title;
        private String author;
        private int copies;

        Book(int id, String title, String author, int copies) {
            this.id = id;
            this.title = title;
            this.author = author;
            this.copies = copies;
        }

        int getId() { return id; }
        String getTitle() { return title; }
        int getCopies() { return copies; }
        void setCopies(int copies) { this.copies = copies; }

        public String toString() {
            return id + " | " + title + " | " + author + " | copies: " + copies;
        }
    }

    // 2. Library
    static class Library {
        private Map<Integer, Book> books = new HashMap<>();
        private Map<String, List<Integer>> issued = new HashMap<>();

        // 3.
        void addBook(Book b) throws DuplicateBookException {
            if (books.containsKey(b.getId())) {
                throw new DuplicateBookException("Book id " + b.getId() + " already exists");
            }
            books.put(b.getId(), b);
            System.out.println("Added: " + b.getTitle());
        }

        // 4.
        void issueBook(int bookId, String student) throws BookNotAvailableException {
            Book b = books.get(bookId);
            if (b == null || b.getCopies() == 0) {
                throw new BookNotAvailableException("Book " + bookId + " is not available");
            }
            b.setCopies(b.getCopies() - 1);
            issued.computeIfAbsent(student, k -> new ArrayList<>()).add(bookId);
            System.out.println("Issued '" + b.getTitle() + "' to " + student);
        }

        // 5.
        void returnBook(int bookId, String student) {
            List<Integer> list = issued.get(student);
            if (list != null && list.remove(Integer.valueOf(bookId))) {
                Book b = books.get(bookId);
                b.setCopies(b.getCopies() + 1);
                System.out.println(student + " returned '" + b.getTitle() + "'");
            } else {
                System.out.println(student + " did not take book " + bookId);
            }
        }

        // 6.
        void showAvailable() {
            List<Book> list = new ArrayList<>(books.values());
            list.sort(Comparator.comparing(Book::getTitle));
            System.out.println("Available books:");
            for (Book b : list) {
                if (b.getCopies() > 0) {
                    System.out.println("  " + b);
                }
            }
            System.out.println("Issued register: " + issued);
        }
    }

    public static void main(String[] args) {

        Library lib = new Library();

        // 7. Menu choices are fixed here so the program runs without input
        int[] choices = {1, 1, 1, 2, 2, 2, 3, 4, 0};
        int step = 0;
        int choice;

        do {
            choice = choices[step++];
            System.out.println("\n--- Choice " + choice + " ---");
            try {
                switch (choice) {
                    case 1:
                        if (step == 1) lib.addBook(new Book(1, "Head First Java", "Kathy Sierra", 2));
                        if (step == 2) lib.addBook(new Book(2, "Let Us C", "Yashavant Kanetkar", 1));
                        if (step == 3) lib.addBook(new Book(1, "Duplicate Entry", "Unknown", 1));
                        break;
                    case 2:
                        if (step == 4) lib.issueBook(2, "Rahul");
                        if (step == 5) lib.issueBook(2, "Priya");
                        if (step == 6) lib.issueBook(1, "Priya");
                        break;
                    case 3:
                        lib.returnBook(2, "Rahul");
                        break;
                    case 4:
                        lib.showAvailable();
                        break;
                    case 0:
                        System.out.println("Exiting library system");
                        break;
                    default:
                        System.out.println("Invalid choice");
                }
            } catch (DuplicateBookException | BookNotAvailableException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 0);
    }
}
