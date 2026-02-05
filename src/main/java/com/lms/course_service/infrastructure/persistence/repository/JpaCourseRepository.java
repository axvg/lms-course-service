package com.lms.course_service.infrastructure.persistence.repository;

import com.lms.course_service.domain.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaCourseRepository extends JpaRepository<Course, Long> {
}
