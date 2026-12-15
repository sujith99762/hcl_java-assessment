
/*
Question: Classes and Objects

Scenario:
Create a Student management program for the training
batch.

Requirements:
1. Create a Student class with private fields (encapsulation).
2. Use a default constructor and a parameterized constructor.
3. Use constructor chaining with this().
4. Use getters and setters with validation.
5. Use a static variable to count the students created.
6. Create a child class HostelStudent and call the parent
   constructor using super().

Concepts:
class, object, constructor, this, super, static,
encapsulation, getters and setters.
*/

class Student_Details {

    static class Student {

        // 1. Private fields
        private int id;
        private String name;
        private double cgpa;

        // 5. Static variable (shared by all objects)
        static int studentCount = 0;

        // 2. Default constructor -> 3. calls the other constructor using this()
        Student() {
            this(0, "Not Assigned", 0.0);
        }

        // 2. Parameterized constructor
        Student(int id, String name, double cgpa) {
            this.id = id;
            this.name = name;
            setCgpa(cgpa);
            studentCount++;
        }

        // 4. Getters and setters
        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getCgpa() {
            return cgpa;
        }

        public void setCgpa(double cgpa) {
            if (cgpa < 0 || cgpa > 10) {
                System.out.println("Invalid CGPA " + cgpa + " for " + name + ", setting 0");
                this.cgpa = 0;
            } else {
                this.cgpa = cgpa;
            }
        }

        void display() {
            System.out.println(id + " | " + name + " | CGPA: " + cgpa);
        }
    }

    // 6. Child class using super()
    static class HostelStudent extends Student {

        private String roomNo;

        HostelStudent(int id, String name, double cgpa, String roomNo) {
            super(id, name, cgpa);
            this.roomNo = roomNo;
        }

        @Override
        void display() {
            super.display();
            System.out.println("    Room No: " + roomNo);
        }
    }

    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student(101, "Rahul", 8.4);
        Student s3 = new Student(102, "Priya", 11.2);    // invalid CGPA
        HostelStudent s4 = new HostelStudent(103, "Kiran", 9.1, "B-204");

        s1.setName("Sneha");
        s3.setCgpa(9.5);

        System.out.println("Student List:");
        s1.display();
        s2.display();
        s3.display();
        s4.display();

        System.out.println("\nTotal students created: " + Student.studentCount);
        System.out.println("Topper name using getter: " + s3.getName());
    }
}
