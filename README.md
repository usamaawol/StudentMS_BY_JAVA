# Student Management System

A console-based Java application for managing student records, built to demonstrate the four fundamental Object-Oriented Programming (OOP) concepts: encapsulation, inheritance, abstraction, and polymorphism.

## Project Overview

The Student Management System solves a common beginner-level problem: keeping track of student records without the overhead of a database. It allows a user to register undergraduate and postgraduate students, list all registered students, search for a specific record by student ID, update a student's personal details, and delete records that are no longer needed.

Users interact with the application entirely through a numbered console menu. The program displays the menu, reads a choice with Java's `Scanner`, performs the requested operation, and shows the menu again until the user chooses to exit. All records are held in an in-memory `ArrayList` while the application is running.

## Features

The application implements the following functionality:

- Add undergraduate students.
- Add postgraduate students.
- View all registered students.
- Search for a student using a student ID.
- Update a student's name, age, and department.
- Delete a student record by student ID.
- Handle invalid menu choices with a clear message.
- Handle invalid student types so that no record is created.
- Exit the application cleanly.

## Technologies Used

| Technology | Role in the project |
|---|---|
| Java | The programming language used for all source files. |
| Java Collections Framework (`ArrayList`) | Temporary in-memory storage for the student records. |
| Java `Scanner` | Reading menu choices and student details from the console. |
| VS Code | Development environment used to write and run the code. |

## Object-Oriented Programming Concepts

The project demonstrates all four pillars of OOP.

### Encapsulation

The `Student` class keeps its attributes `private`, so they cannot be read or changed directly from outside the class. Access happens only through public getters and setters. Note that `studentId` has a getter but no setter, because the ID identifies the record and must stay fixed.

```java
public abstract class Student {
    private String studentId;
    private String name;
    private int age;
    private String department;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
```

### Inheritance

`UndergraduateStudent` and `PostgraduateStudent` both extend the abstract `Student` class, so they inherit its attributes, getters, setters, and constructor behaviour without redefining them.

```java
public class UndergraduateStudent extends Student {
    public UndergraduateStudent(String studentId, String name, int age, String department) {
        super(studentId, name, age, department);
    }
}
```

The `super(...)` call reuses the parent constructor, so the shared attributes are stored once in the `Student` class and no subclass duplicates them.

### Abstraction

`Student` is an abstract class. It defines what every student has, but it cannot be instantiated directly. The `displayDetails()` method is declared abstract, which forces each subclass to provide its own version of it.

```java
public abstract class Student {
    public abstract void displayDetails();
}
```

### Polymorphism

`StudentManager` stores every record in a single `ArrayList<Student>`, which can hold both student types because both are subclasses of `Student`.

```java
private ArrayList<Student> students = new ArrayList<Student>();
```

When the manager displays the records, it calls the same method on every element of the list:

```java
for (Student student : students) {
    student.displayDetails();
}
```

The Java runtime decides at runtime which version of `displayDetails()` runs based on the actual object type, so an `UndergraduateStudent` prints `Student Type: Undergraduate` and a `PostgraduateStudent` prints `Student Type: Postgraduate`, even though both are referenced as `Student`.

## Project Structure

```text
StudentManagementSystem/
├── src/
│   ├── model/
│   │   ├── Student.java
│   │   ├── UndergraduateStudent.java
│   │   └── PostgraduateStudent.java
│   ├── service/
│   │   └── StudentManager.java
│   └── Main.java
├── README.md
└── .gitignore
```

The `out/` directory may appear after compilation and contains generated `.class` files. It is build output, not source code.

## Explanation of Source Files

| File | Responsibility |
|---|---|
| `src/model/Student.java` | Abstract parent class. Stores the common attributes (`studentId`, `name`, `age`, `department`), exposes getters and setters, and declares the abstract `displayDetails()` method. |
| `src/model/UndergraduateStudent.java` | Subclass of `Student` representing an undergraduate student. Its constructor calls `super(...)`, and it overrides `displayDetails()` to print `Student Type: Undergraduate` along with the common details. |
| `src/model/PostgraduateStudent.java` | Subclass of `Student` representing a postgraduate student. Its constructor calls `super(...)`, and it overrides `displayDetails()` to print `Student Type: Postgraduate` along with the common details. |
| `src/service/StudentManager.java` | Service class holding the `ArrayList<Student>`. Provides `addStudent`, `viewAllStudents`, `searchStudent`, `updateStudent`, and `deleteStudent`, all operating in memory. |
| `src/Main.java` | Application entry point. Prints the console menu, reads the user's choice with a `Scanner`, collects the required input for each operation, and delegates the work to `StudentManager`. |

## Requirements

To compile and run this project, you need:

- A Java Development Kit (JDK) installed on your machine.
- A terminal, or an IDE such as VS Code with an integrated terminal.

## Installation and Setup

1. Clone the repository (replace the placeholder URL with the actual repository URL if one is configured):

   ```bash
   git clone <repository-url>
   ```

2. Open the cloned project directory:

   ```bash
   cd StudentManagementSystem
   ```

3. Open a terminal in the project root (the `StudentManagementSystem` directory). In VS Code, you can use the integrated terminal (`Terminal` > `New Terminal`).

## How to Compile and Run

Make sure your terminal is inside the `StudentManagementSystem` directory. The source files live under `src/`, so the compiler is given that path explicitly.

Compile the project:

```bash
javac -d out src/model/*.java src/service/*.java src/Main.java
```

- `javac` is the Java compiler.
- `-d out` places the generated `.class` files into the `out` directory.
- `src/model/*.java`, `src/service/*.java`, and `src/Main.java` are the five source files to compile. The compiler resolves the `model` and `service` package references automatically.

Run the application:

```bash
java -cp out Main
```

- `java` starts the Java runtime.
- `-cp out` tells the runtime to look for compiled classes in the `out` directory.
- `Main` is the entry class containing the `main` method.

The application then shows the console menu and waits for input.

## How to Use the Application

After starting the program, the following menu appears:

```text
========================================

       STUDENT MANAGEMENT SYSTEM

========================================

1. Add Student
2. View All Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit

========================================

Enter your choice:
```

Each option works as follows:

1. **Add Student** - Choose the student type (`1` for Undergraduate, `2` for Postgraduate), then enter the student ID, name, age, and department when prompted. A record of the chosen type is created and stored.
2. **View All Students** - Displays the details of every registered student, separated by a line. If no records exist, the message `No student records found.` is shown.
3. **Search Student** - Enter a student ID. If the record exists, its full details are displayed; otherwise `Student not found.` is shown.
4. **Update Student** - Enter a student ID, then the new name, new age, and new department. The name, age, and department of the matching record are updated, while the student ID and student type remain unchanged.
5. **Delete Student** - Enter a student ID. If the record exists it is removed; otherwise `Student not found.` is shown.
6. **Exit** - Closes the console input and ends the application.

Example input for adding a student:

```text
Enter your choice: 1
Select student type:
1. Undergraduate
2. Postgraduate
Enter your choice: 1
Enter student ID: STU-001
Enter name: John Doe
Enter age: 20
Enter department: Computer Science
```

A matching record for a postgraduate student could use `STU-002`, `Jane Smith`, age `24`, and department `Software Engineering`.

## Testing

The application was tested manually from the console after compiling all five source files successfully. The following scenarios were verified:

| Test | Result |
|---|---|
| Add an undergraduate student | Record added and confirmed with a success message. |
| Add a postgraduate student | Record added and confirmed with a success message. |
| View all students | Both records listed with the correct student type, ID, name, age, and department. |
| Search for an existing student ID | The matching record was displayed. |
| Search for a nonexistent student ID | `Student not found.` was displayed. |
| Update an existing student's name, age, and department | The record was updated; the ID and student type stayed unchanged. |
| Verify the update by viewing all students | The updated details appeared in the listing. |
| Update a nonexistent student ID | `Student not found.` was displayed. |
| Delete an existing student | Record removed with a success message. |
| Delete a nonexistent student | `Student not found.` was displayed. |
| View all students after deletion | Only the remaining records were listed; an empty list showed `No student records found.` |
| Invalid menu choice | A message asked for a number from 1 to 6, and the menu was shown again. |
| Invalid student type | The message `Invalid student type. Student was not added.` was shown and no record was created. |
| Exit the application | The program printed a goodbye message and terminated normally. |

Records remained available throughout the running session: students added early could still be searched, updated, and deleted many menu cycles later.

## Data Storage and Limitations

- Student records are stored in an `ArrayList<Student>` inside `StudentManager`.
- Data exists only while the application is running.
- All records are lost when the application exits.
- There is no database and no file-based storage of student records.

## Future Improvements

Possible enhancements for a later version include:

- Database integration for permanent record storage.
- Persistent file-based storage as an alternative to a database.
- Improved input validation, such as rejecting non-numeric input where a number is expected.
- Prevention of duplicate student IDs when adding a student.
- Additional student information fields, for example email address or enrolled courses.

## Author

- **Usama Awol**
- GitHub: [usamaawol](https://github.com/usamaawol)

## License

No license has been specified for this project yet.
