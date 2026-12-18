package model;

/**
 * Subclass representing an undergraduate student.
 *
 * This class demonstrates INHERITANCE: it reuses the common student data
 * and behaviour from the abstract Student class, and adds its own version
 * of displayDetails(). This is also POLYMORPHISM: the same method call
 * behaves differently for each student type.
 */
public class UndergraduateStudent extends Student {

    /**
     * Constructor for an undergraduate student.
     * Calls super(...) so the parent class stores all common attributes.
     */
    public UndergraduateStudent(String studentId, String name, int age, String department) {
        super(studentId, name, age, department);
    }

    /**
     * Prints the details of this undergraduate student.
     * This overrides the abstract method declared in Student, and reads the
     * common attributes through the getter methods inherited from Student.
     */
    @Override
    public void displayDetails() {
        System.out.println("Student Type: Undergraduate");
        System.out.println("Student ID: " + getStudentId());
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Department: " + getDepartment());
    }
}
