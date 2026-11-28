package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.List;

public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService() {
        this(new CourseRepository());
    }

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course addCourse(String courseName, String description, int durationInWeeks) {
        String cleanDescription = description == null ? "" : description.trim();
        Course course = new Course(IdGenerator.getNextCourseId(),
                InputValidator.requireText(courseName, "Course name"),
                cleanDescription, InputValidator.requirePositive(durationInWeeks, "Course duration"));
        return courseRepository.save(course);
    }

    public Course findCourseById(int id) {
        return courseRepository.findById(id);
    }

    public List<Course> listCourses() {
        return courseRepository.findAll();
    }

    public Course setCourseActive(int id, boolean active) {
        Course course = findCourseById(id);
        course.setActive(active);
        return course;
    }
}
