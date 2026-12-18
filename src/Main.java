import java.util.Scanner;

import model.PostgraduateStudent;
import model.Student;
import model.UndergraduateStudent;
import service.StudentManager;

/**
 * Entry point of the Student Management System.
 *
 * This class shows a console menu, reads the user's choice with a Scanner,
 * and calls the matching method of StudentManager. All student records stay
 * in memory and are lost when the program exits.
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        boolean running = true;

        System.out.println("Welcome to the Student Management System!");

        while (running) {
            // Show the main menu on every loop iteration.
            System.out.println();
            System.out.println("========================================");
            System.out.println();
            System.out.println("       STUDENT MANAGEMENT SYSTEM");
            System.out.println();
            System.out.println("========================================");
            System.out.println();
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.println();
            System.out.println("========================================");
            System.out.println();
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume the rest of the choice line

            switch (choice) {
                case 1:
                    addStudent(scanner, manager);
                    break;
                case 2:
                    manager.viewAllStudents();
                    break;
                case 3:
                    searchStudent(scanner, manager);
                    break;
                case 4:
                    updateStudent(scanner, manager);
                    break;
                case 5:
                    deleteStudent(scanner, manager);
                    break;
                case 6:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number from 1 to 6.");
            }
        }

        scanner.close();
    }

    /**
     * Reads the details of a new student and adds it to the manager.
     * The user picks the student type, and the matching subclass object
     * is created and stored as a Student reference.
     */
    private static void addStudent(Scanner scanner, StudentManager manager) {
        System.out.println("Select student type:");
        System.out.println("1. Undergraduate");
        System.out.println("2. Postgraduate");
        System.out.print("Enter your choice: ");
        int type = scanner.nextInt();
        scanner.nextLine();

        String studentId = readId(scanner);
        String name = readField(scanner, "name");
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        String department = readField(scanner, "department");

        Student student;

        if (type == 1) {
            student = new UndergraduateStudent(studentId, name, age, department);
        } else if (type == 2) {
            student = new PostgraduateStudent(studentId, name, age, department);
        } else {
            System.out.println("Invalid student type. Student was not added.");
            return;
        }

        manager.addStudent(student);
    }

    /**
     * Reads a student ID and shows the matching record, if any.
     */
    private static void searchStudent(Scanner scanner, StudentManager manager) {
        Student student = manager.searchStudent(readId(scanner));

        if (student == null) {
            System.out.println("Student not found.");
        } else {
            student.displayDetails();
        }
    }

    /**
     * Reads a student ID and the new details, then updates the record.
     */
    private static void updateStudent(Scanner scanner, StudentManager manager) {
        String studentId = readId(scanner);
        String newName = readField(scanner, "new name");
        System.out.print("Enter new age: ");
        int newAge = scanner.nextInt();
        scanner.nextLine();
        String newDepartment = readField(scanner, "new department");

        boolean updated = manager.updateStudent(studentId, newName, newAge, newDepartment);

        if (updated) {
            System.out.println("Student updated successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    /**
     * Reads a student ID and removes the matching record, if any.
     */
    private static void deleteStudent(Scanner scanner, StudentManager manager) {
        boolean removed = manager.deleteStudent(readId(scanner));

        if (removed) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    /**
     * Reads a student ID from the console.
     */
    private static String readId(Scanner scanner) {
        System.out.print("Enter student ID: ");
        return scanner.nextLine();
    }

    /**
     * Reads a single text field such as the name or department.
     */
    private static String readField(Scanner scanner, String fieldName) {
        System.out.print("Enter " + fieldName + ": ");
        return scanner.nextLine();
    }
}
