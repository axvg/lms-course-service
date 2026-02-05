package com.lms.course_service.infrastructure.web.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateCourseRequest {
    @NotBlank
    private String title;
    private String description;
    @NotBlank
    private String instructor;
}
