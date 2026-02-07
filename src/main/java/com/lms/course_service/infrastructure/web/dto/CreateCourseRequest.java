package com.lms.course_service.infrastructure.web.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateCourseRequest(
        @NotBlank String title,
        String description,
        @NotBlank String instructor
) {}
