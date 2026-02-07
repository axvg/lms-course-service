package com.lms.course_service.application;

import com.lms.course_service.domain.model.Course;
import com.lms.course_service.domain.repository.CourseRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ListCoursesUseCase {

    private final CourseRepository courseRepository;

    public ListCoursesUseCase(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> listAll() {
        return courseRepository.findAll();
    }

    public Course findById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Course not found: " + id));
    }
}
