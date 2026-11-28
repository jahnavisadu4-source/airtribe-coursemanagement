# LearnTrack

LearnTrack is a console-based student and course management system written in Core Java. It manages students, courses, and enrollments in memory using `ArrayList`.

## Requirements

- JDK 8 or newer (the project is configured for JDK 25)
- A terminal or Java IDE

## Compile and run

From the project root, run:

```text
javac -d out -sourcepath src src\com\airtribe\learntrack\Main.java
java -cp out com.airtribe.learntrack.Main
```

In IntelliJ IDEA, open `src\com\airtribe\learntrack\Main.java` and run its `main` method. Data is held in memory and is cleared when the application exits.

## Features

- Add, list, search, update, deactivate, and remove students through the service layer
- Add and list courses, and activate or deactivate them
- Enroll active students in active courses; list, complete, or cancel enrollments
- Handle invalid menu input and missing entity IDs with clear messages

## Class diagram

```mermaid
classDiagram
    Person <|-- Student
    StudentRepository o-- Student
    CourseRepository o-- Course
    EnrollmentRepository o-- Enrollment
    StudentService --> StudentRepository
    CourseService --> CourseRepository
    EnrollmentService --> EnrollmentRepository
    EnrollmentService --> StudentService
    EnrollmentService --> CourseService
    Main --> StudentService
    Main --> CourseService
    Main --> EnrollmentService
    class Person {
        -int id
        -String firstName
        -String lastName
        -String email
        +getDisplayName() String
    }
    class Student {
        -String batch
        -boolean active
        +getDisplayName() String
    }
    class Course {
        -int id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
    }
    class Enrollment {
        -int id
        -int studentId
        -int courseId
        -LocalDate enrollmentDate
        -EnrollmentStatus status
    }
```

See [Design Notes](docs/Design_Notes.md), [Setup Instructions](docs/Setup_Instructions.md), and [JVM Basics](docs/JVM_Basics.md).
