package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class StudentRepository {
    private final List<Student> students = new ArrayList<Student>();

    public Student save(Student student) {
        students.add(student);
        return student;
    }

    public Student findById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        throw new EntityNotFoundException("Student with ID " + id + " was not found.");
    }

    public List<Student> findAll() {
        return new ArrayList<Student>(students);
    }

    public void deleteById(int id) {
        students.remove(findById(id));
    }
}
