package com.airtribe.learntrack;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.InputValidator;

import java.util.List;
import java.util.Scanner;

public class Main {
    private final Scanner scanner = new Scanner(System.in);
    private final StudentService studentService = new StudentService(new StudentRepository());
    private final CourseService courseService = new CourseService(new CourseRepository());
    private final EnrollmentService enrollmentService =
            new EnrollmentService(studentService, courseService, new EnrollmentRepository());

    public static void main(String[] args) {
        new Main().run();
    }

    private void run() {
        boolean running = true;
        while (running && scanner.hasNextLine()) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (InputValidator.parseInteger(choice, "menu option")) {
                    case MenuOptions.ADD_STUDENT:
                        addStudent();
                        break;
                    case MenuOptions.LIST_STUDENTS:
                        listStudents();
                        break;
                    case MenuOptions.FIND_STUDENT:
                        searchStudent();
                        break;
                    case MenuOptions.DEACTIVATE_STUDENT:
                        deactivateStudent();
                        break;
                    case MenuOptions.ADD_COURSE:
                        addCourse();
                        break;
                    case MenuOptions.LIST_COURSES:
                        listCourses();
                        break;
                    case MenuOptions.CHANGE_COURSE_STATUS:
                        changeCourseStatus();
                        break;
                    case MenuOptions.ENROLL_STUDENT:
                        enrollStudent();
                        break;
                    case MenuOptions.LIST_STUDENT_ENROLLMENTS:
                        listStudentEnrollments();
                        break;
                    case MenuOptions.UPDATE_ENROLLMENT_STATUS:
                        updateEnrollmentStatus();
                        break;
                    case MenuOptions.EXIT:
                        running = false;
                        System.out.println(AppConstants.GOODBYE);
                        break;
                    default:
                        System.out.println(AppConstants.INVALID_MENU_OPTION);
                }
            } catch (EntityNotFoundException | InvalidInputException exception) {
                System.out.println("Error: " + exception.getMessage());
            }
            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println(AppConstants.APP_TITLE);
        System.out.println(MenuOptions.ADD_STUDENT + ". Add student");
        System.out.println(MenuOptions.LIST_STUDENTS + ". View students");
        System.out.println(MenuOptions.FIND_STUDENT + ". Search student by ID");
        System.out.println(MenuOptions.DEACTIVATE_STUDENT + ". Deactivate student");
        System.out.println(MenuOptions.ADD_COURSE + ". Add course");
        System.out.println(MenuOptions.LIST_COURSES + ". View courses");
        System.out.println(MenuOptions.CHANGE_COURSE_STATUS + ". Activate/deactivate course");
        System.out.println(MenuOptions.ENROLL_STUDENT + ". Enroll student in course");
        System.out.println(MenuOptions.LIST_STUDENT_ENROLLMENTS + ". View a student's enrollments");
        System.out.println(MenuOptions.UPDATE_ENROLLMENT_STATUS + ". Complete/cancel enrollment");
        System.out.println(MenuOptions.EXIT + ". Exit");
        System.out.print(AppConstants.MENU_PROMPT);
    }

    private void addStudent() {
        String firstName = readLine("First name: ");
        String lastName = readLine("Last name: ");
        String email = readLine("Email (optional): ");
        String batch = readLine("Batch: ");
        Student student = studentService.addStudent(firstName, lastName, email, batch);
        System.out.println("Added " + student);
    }

    private void listStudents() {
        List<Student> students = studentService.listStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student student : students) {
            System.out.println(student);
        }
    }

    private void searchStudent() {
        int id = readInteger("Student ID: ");
        System.out.println(studentService.findStudentById(id));
    }

    private void deactivateStudent() {
        int id = readInteger("Student ID: ");
        System.out.println("Deactivated " + studentService.deactivateStudent(id));
    }

    private void addCourse() {
        String name = readLine("Course name: ");
        String description = readLine("Description: ");
        int duration = readInteger("Duration in weeks: ");
        System.out.println("Added " + courseService.addCourse(name, description, duration));
    }

    private void listCourses() {
        List<Course> courses = courseService.listCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }
        for (Course course : courses) {
            System.out.println(course);
        }
    }

    private void changeCourseStatus() {
        int id = readInteger("Course ID: ");
        String answer = readLine("Activate this course? (y/n): ");
        if (!"y".equalsIgnoreCase(answer) && !"n".equalsIgnoreCase(answer)) {
            throw new InvalidInputException("Enter y or n.");
        }
        System.out.println(courseService.setCourseActive(id, "y".equalsIgnoreCase(answer)));
    }

    private void enrollStudent() {
        int studentId = readInteger("Student ID: ");
        int courseId = readInteger("Course ID: ");
        System.out.println("Enrolled " + enrollmentService.enrollStudent(studentId, courseId));
    }

    private void listStudentEnrollments() {
        int studentId = readInteger("Student ID: ");
        List<Enrollment> enrollments = enrollmentService.listEnrollmentsForStudent(studentId);
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found for that student.");
            return;
        }
        for (Enrollment enrollment : enrollments) {
            System.out.println(enrollment);
        }
    }

    private void updateEnrollmentStatus() {
        int enrollmentId = readInteger("Enrollment ID: ");
        String answer = readLine("Mark as completed or cancelled? (c/x): ");
        if ("c".equalsIgnoreCase(answer)) {
            System.out.println(enrollmentService.markCompleted(enrollmentId));
        } else if ("x".equalsIgnoreCase(answer)) {
            System.out.println(enrollmentService.cancelEnrollment(enrollmentId));
        } else {
            throw new InvalidInputException("Enter c for completed or x for cancelled.");
        }
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            throw new InvalidInputException("Input ended unexpectedly.");
        }
        return scanner.nextLine().trim();
    }

    private int readInteger(String prompt) {
        return InputValidator.parseInteger(readLine(prompt), "number");
    }
}
