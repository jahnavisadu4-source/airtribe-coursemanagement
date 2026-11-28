package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.List;

public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService() {
        this(new StudentRepository());
    }

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student addStudent(String firstName, String lastName, String email, String batch) {
        Student student = new Student(IdGenerator.getNextStudentId(),
                InputValidator.requireText(firstName, "First name"),
                InputValidator.requireText(lastName, "Last name"),
                normalizeOptional(email),
                InputValidator.requireText(batch, "Batch"));
        return studentRepository.save(student);
    }

    public Student addStudent(String firstName, String lastName, String batch) {
        return addStudent(firstName, lastName, null, batch);
    }

    public Student findStudentById(int id) {
        return studentRepository.findById(id);
    }

    public List<Student> listStudents() {
        return studentRepository.findAll();
    }

    public Student updateStudent(int id, String firstName, String lastName, String email, String batch) {
        Student student = findStudentById(id);
        student.setFirstName(InputValidator.requireText(firstName, "First name"));
        student.setLastName(InputValidator.requireText(lastName, "Last name"));
        student.setEmail(normalizeOptional(email));
        student.setBatch(InputValidator.requireText(batch, "Batch"));
        return student;
    }

    public void removeStudent(int id) {
        studentRepository.deleteById(id);
    }

    public Student deactivateStudent(int id) {
        Student student = findStudentById(id);
        student.setActive(false);
        return student;
    }

    private String normalizeOptional(String value) {
        return value == null || value.trim().isEmpty() ? null : value.trim();
    }
}
