package com.lms.course_service.infrastructure.web.controller;

import com.lms.course_service.application.CreateCourseUseCase;
import com.lms.course_service.application.ListCoursesUseCase;
import com.lms.course_service.application.PublishCourseUseCase;
import com.lms.course_service.domain.model.Course;
import com.lms.course_service.infrastructure.web.dto.CourseResponse;
import com.lms.course_service.infrastructure.web.dto.CreateCourseRequest;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "http://localhost:3000")
public class CourseController {
    private final CreateCourseUseCase createCourseUseCase;
    private final PublishCourseUseCase publishCourseUseCase;
    private final ListCoursesUseCase listCoursesUseCase;

    public CourseController(
            CreateCourseUseCase createCourseUseCase,
            PublishCourseUseCase publishCourseUseCase,
            ListCoursesUseCase listCoursesUseCase) {
        this.createCourseUseCase = createCourseUseCase;
        this.publishCourseUseCase = publishCourseUseCase;
        this.listCoursesUseCase = listCoursesUseCase;
    }

    @PostMapping
    public ResponseEntity<CourseResponse> createCourse(@Valid @RequestBody CreateCourseRequest request) {
        Course course = createCourseUseCase.createCourse(
                request.title(),
                request.description(),
                request.instructor()
        );
        return ResponseEntity.ok(CourseResponse.from(course));
    }

    @PostMapping("/{id}/publish")
    public ResponseEntity<CourseResponse> publishCourse(
            @PathVariable Long id,
            @RequestParam double price) {

        Course course = publishCourseUseCase.publishCourse(id, price);
        return ResponseEntity.ok(CourseResponse.from(course));
    }

    @GetMapping
    public ResponseEntity<List<CourseResponse>> listCourses() {
        List<CourseResponse> courses = listCoursesUseCase.listAll().stream()
                .map(CourseResponse::from)
                .toList();
        return ResponseEntity.ok(courses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseResponse> getCourse(@PathVariable Long id) {
        Course course = listCoursesUseCase.findById(id);
        return ResponseEntity.ok(CourseResponse.from(course));
    }
}
