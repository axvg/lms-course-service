package com.lms.course_service.application;

import com.lms.course_service.domain.event.CourseCreatedEvent;
import com.lms.course_service.domain.model.Course;
import com.lms.course_service.domain.repository.CourseRepository;
import com.lms.course_service.infrastructure.event.KafkaEventPublisher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class CreateCourseUseCase {
    private final CourseRepository repository;
    private final KafkaEventPublisher eventPublisher;

    @Transactional
    public Course createCourse(String title, String description, String instructor) {
        Course course = Course.builder()
                .title(title)
                .description(description)
                .instructor(instructor)
                .status(Course.CourseStatus.DRAFT)
                .build();

        Course saved = repository.save(course);
        log.info("Course created: {}", saved.getId());

        eventPublisher.publish(new CourseCreatedEvent(
                saved.getId().toString(),
                saved.getTitle(),
                saved.getInstructor()
        ));

        return saved;
    }
}
