package com.lms.course_service.infrastructure.persistence.adapter;

import com.lms.course_service.domain.model.Course;
import com.lms.course_service.domain.repository.CourseRepository;
import com.lms.course_service.infrastructure.persistence.repository.JpaCourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CourseRepositoryAdapter implements CourseRepository {
    private final JpaCourseRepository jpaRepository;

    @Override
    public Course save(Course course) {
        return jpaRepository.save(course);
    }

    @Override
    public Optional<Course> findById(Long courseId) {
        return jpaRepository.findById(courseId);
    }

    @Override
    public List<Course> findAll() {
        return jpaRepository.findAll();
    }
}
