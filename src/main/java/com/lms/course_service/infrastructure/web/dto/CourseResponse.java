package com.lms.course_service.infrastructure.web.dto;

import com.lms.course_service.domain.model.Course;
import java.time.LocalDateTime;

public record CourseResponse(
        Long id,
        String title,
        String description,
        String instructor,
        String status,
        LocalDateTime createdAt
) {

    public static CourseResponse from(Course course) {
        return new CourseResponse(
                course.getId(),
                course.getTitle(),
                course.getDescription(),
                course.getInstructor(),
                course.getStatus() != null ? course.getStatus().name() : null,
                course.getCreatedAt()
        );
    }
}
