
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Creating an ArrayList to store Student objects
        ArrayList<Student> students = new ArrayList<>();

        // Adding student records
        students.add(new Student(101, "Ananya", "CSE"));
        students.add(new Student(102, "Rahul", "IT"));
        students.add(new Student(103, "Priya", "ECE"));

        // Displaying all students
        System.out.println("STUDENT RECORDS");
        for (Student student : students) {
            student.display();
        }

        // Searching for a student
        int searchId = 102;
        boolean found = false;

        for (Student student : students) {
            if (student.getId() == searchId) {
                System.out.println("Student Found:");
                student.display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }

        // Updating student details
        for (Student student : students) {
            if (student.getId() == 103) {
                student.setName("Priya Sharma");
                System.out.println("Student updated successfully.");
                break;
            }
        }

        // Removing a student
        students.removeIf(student -> student.getId() == 101);

        // Displaying updated records
        System.out.println("\nUPDATED STUDENT RECORDS");

        for (Student student : students) {
            student.display();
        }

        // Displaying total number of students
        System.out.println("Total Students: " + students.size());

        // Searching for an invalid student ID
        int invalidId = 999;
        boolean studentExists = false;

        for (Student student : students) {
            if (student.getId() == invalidId) {
                studentExists = true;
                break;
            }
        }

        if (!studentExists) {
            System.out.println("Student with ID " + invalidId + " not found.");
        }

        // Checking whether collection is empty
        if (students.isEmpty()) {
            System.out.println("Student collection is empty.");
        } else {
            System.out.println("Student collection is not empty.");
        }

        // Testing empty collection
        students.clear();

        if (students.isEmpty()) {
            System.out.println("All student records cleared.");
            System.out.println("Student collection is now empty.");
        }
    }
}
