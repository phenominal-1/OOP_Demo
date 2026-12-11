
public class hello {

    // Student class
    static class Student {

        // Student attributes
        String name;
        int age;
        String registrationNumber;
        String course;
        double marks;

        // 1. No-argument constructor
        Student() {

            name = "Unknown";
            age = 0;
            registrationNumber = "Not Assigned";
            course = "Not Assigned";
            marks = 0.0;

        }

        // 2. Parameterized constructor
        Student(String name, int age, String registrationNumber,
                String course, double marks) {

            this.name = name;
            this.age = age;
            this.registrationNumber = registrationNumber;
            this.course = course;
            this.marks = marks;

        }

        // 3. Another overloaded constructor
        Student(String name, int age, String course) {

            this.name = name;
            this.age = age;
            this.course = course;
            this.registrationNumber = "Pending";
            this.marks = 0.0;

        }

        // Method to display student information
        void displayDetails() {

            System.out.println("\n----- STUDENT DETAILS -----");

            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("Registration Number: " + registrationNumber);
            System.out.println("Course: " + course);
            System.out.println("Marks: " + marks);

            System.out.println("---------------------------");

        }

        // Method to update student marks
        void updateMarks(double newMarks) {

            if (newMarks >= 0 && newMarks <= 100) {

                marks = newMarks;
                System.out.println("Marks updated successfully!");

            } else {

                System.out.println("Invalid marks! Enter a value between 0 and 100.");

            }

        }

    }

    // Main method
    public static void main(String[] args) {

        // Creating student objects using different constructors

        Student student1 = new Student();

        Student student2 = new Student(
                "Keith",
                19,
                "CS001",
                "Computer Science",
                85.5
        );

        Student student3 = new Student(
                "John",
                21,
                "Information Technology"
        );
        Student student4 = new Student(
                "Henry",
                20,
                "Computer Science"
            
        );

        // Displaying student information

        System.out.println("UNIVERSITY STUDENT MANAGEMENT SYSTEM");

        student1.displayDetails();

        student2.displayDetails();

        student3.displayDetails();

        student4.displayDetails();

        // Updating student marks

        System.out.println("\nUpdating Keith's marks...");

        student2.updateMarks(92.0);

        // Displaying updated information

        student2.displayDetails();

        // Testing invalid marks

        student2.updateMarks(150);
        student3.updateMarks(78);
        student3.displayDetails();
    }

}

 