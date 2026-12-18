package service;

import java.util.ArrayList;

import model.Student;

/**
 * Service class that manages student records in memory.
 *
 * All students are kept in an ArrayList<Student>. Because Student is an
 * abstract parent class, the list can hold both UndergraduateStudent and
 * PostgraduateStudent objects, and each one keeps its own behaviour.
 */
public class StudentManager {

    // Temporary in-memory storage for all student records.
    private ArrayList<Student> students = new ArrayList<Student>();

    /**
     * Adds a student record to the list.
     *
     * The parameter type is the abstract Student class, so any subclass of
     * Student can be passed in here.
     */
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully.");
    }

    /**
     * Displays the details of every registered student.
     *
     * Each object prints itself using its own version of displayDetails(),
     * which is polymorphism in action.
     */
    public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student student : students) {
            student.displayDetails();
            System.out.println("--------------------");
        }
    }

    /**
     * Searches for a student by ID.
     *
     * Returns the matching Student object, or null if no student has that ID.
     */
    public Student searchStudent(String studentId) {
        for (Student student : students) {
            if (student.getStudentId().equals(studentId)) {
                return student;
            }
        }
        return null;
    }

    /**
     * Deletes the student with the matching ID.
     *
     * Returns true if a record was removed, or false if the ID was not found.
     */
    public boolean deleteStudent(String studentId) {
        for (Student student : students) {
            if (student.getStudentId().equals(studentId)) {
                students.remove(student);
                return true;
            }
        }
        return false;
    }

    /**
     * Updates the name, age, and department of the student with the given ID.
     *
     * Returns true when a matching record was found and updated, or false
     * when no student has that ID. The student ID and the student category
     * (undergraduate or postgraduate) stay unchanged.
     */
    public boolean updateStudent(String studentId, String newName, int newAge, String newDepartment) {
        for (Student student : students) {
            if (student.getStudentId().equals(studentId)) {
                student.setName(newName);
                student.setAge(newAge);
                student.setDepartment(newDepartment);
                return true;
            }
        }
        return false;
    }
}
