package com.example.bai2.service;

import com.example.bai2.exception.CourseNotFoundException;
import com.example.bai2.model.Course;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
@Slf4j
public class CourseService {

    private final List<Course> courses = new ArrayList<>();
    private final AtomicLong currentId = new AtomicLong(1);

    public List<Course> getAllCourses() {
        return courses;
    }

    public Course getCourseById(Long id) {
        return courses.stream()
                .filter(course -> course.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> {
                    log.warn("Course not found. id={}", id);
                    return new CourseNotFoundException(id);
                });
    }

    public Course createCourse(Course course) {
        course.setId(currentId.getAndIncrement());
        courses.add(course);

        log.info("Created course successfully. id={}, courseName={}",
                course.getId(), course.getCourseName());

        return course;
    }

    public Course updateCourse(Long id, Course request) {
        Course existingCourse = courses.stream()
                .filter(course -> course.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> {
                    log.warn("Cannot update. Course not found. id={}", id);
                    return new CourseNotFoundException(id);
                });

        existingCourse.setCourseName(request.getCourseName());
        existingCourse.setInstructor(request.getInstructor());
        existingCourse.setDurationHours(request.getDurationHours());
        existingCourse.setFee(request.getFee());

        log.info("Updated course successfully. id={}, courseName={}",
                existingCourse.getId(), existingCourse.getCourseName());

        return existingCourse;
    }

    public void deleteCourse(Long id) {
        Course existingCourse = courses.stream()
                .filter(course -> course.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> {
                    log.warn("Cannot delete. Course not found. id={}", id);
                    return new CourseNotFoundException(id);
                });

        courses.remove(existingCourse);
    }
}
