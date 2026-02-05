package com.lms.course_service.application;

import com.lms.course_service.domain.event.CoursePublishedEvent;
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
public class PublishCourseUseCase {
    private final CourseRepository repository;
    private final KafkaEventPublisher eventPublisher;

    @Transactional
    public Course publishCourse(Long courseId, double price) {
        Course course = repository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Course not found"));

        if (course.getStatus() != Course.CourseStatus.PUBLISHED) {
            course.setStatus(Course.CourseStatus.PUBLISHED);
        }

        Course saved = repository.save(course);
        log.info("Course published: {}", saved.getId());

        eventPublisher.publish(new CoursePublishedEvent(
                saved.getId().toString(),
                saved.getTitle(),
                price
        ));

        return saved;
    }
}
