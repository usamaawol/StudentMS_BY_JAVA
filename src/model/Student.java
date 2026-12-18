package model;

/**
 * Abstract parent class representing a common student.
 *
 * This class demonstrates ABSTRACTION: it defines what every student has
 * (id, name, age, department) but leaves the details of HOW a student is
 * displayed to each subclass.
 *
 * Because the class contains an abstract method, it cannot be instantiated
 * directly. Only subclasses such as UndergraduateStudent and
 * PostgraduateStudent can be created as objects.
 */
public abstract class Student {

    // Common attributes shared by all types of students.
    private String studentId;
    private String name;
    private int age;
    private String department;

    /**
     * Constructor that initializes the common attributes of a student.
     *
     * Subclasses will call this constructor using super(...) to reuse
     * the shared initialization code.
     */
    public Student(String studentId, String name, int age, String department) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.department = department;
    }

    /**
     * Abstract method that each subclass must implement.
     *
     * Every type of student displays its details differently, so the exact
     * behaviour is decided by UndergraduateStudent and PostgraduateStudent.
     */
    public abstract void displayDetails();

    /**
     * Returns the student ID.
     *
     * These getter methods let subclasses read the common attributes without
     * storing duplicate copies of them.
     */
    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getDepartment() {
        return department;
    }

    /**
     * Setter methods that allow changing the details of an existing student.
     * The student ID has no setter because it identifies the record.
     */
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
