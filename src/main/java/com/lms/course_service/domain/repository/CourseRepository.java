package com.lms.course_service.domain.repository;

import com.lms.course_service.domain.model.Course;

import java.util.List;
import java.util.Optional;

public interface CourseRepository {
    Course save(Course course);
    Optional<Course> findById(Long courseId);
    List<Course> findAll();
}
