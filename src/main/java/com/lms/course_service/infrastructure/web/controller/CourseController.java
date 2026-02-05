package com.lms.course_service.infrastructure.web.controller;

import com.lms.course_service.application.CreateCourseUseCase;
import com.lms.course_service.application.PublishCourseUseCase;
import com.lms.course_service.domain.model.Course;
import com.lms.course_service.infrastructure.web.dto.CreateCourseRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CreateCourseUseCase createCourseUseCase;
    private final PublishCourseUseCase publishCourseUseCase;

    @PostMapping
    public ResponseEntity<Course> createCourse(@Valid @RequestBody CreateCourseRequest request) {
        Course course = createCourseUseCase.createCourse(
                request.getTitle(),
                request.getDescription(),
                request.getInstructor()
        );
        return ResponseEntity.ok(course);
    }

    @PostMapping("/{id}/publish")
    public ResponseEntity<Course> publishCourse(
            @PathVariable Long id,
            @RequestParam double price) {

        Course course = publishCourseUseCase.publishCourse(id, price);
        return ResponseEntity.ok(course);
    }
}
