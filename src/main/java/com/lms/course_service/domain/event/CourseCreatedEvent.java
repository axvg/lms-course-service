package com.lms.course_service.domain.event;

public class CourseCreatedEvent extends DomainEvent {
    private final String courseId;
    private final String title;
    private final String instructor;

    public CourseCreatedEvent(String courseId, String title, String instructor) {
        super("CourseCreatedEvent");
        this.courseId = courseId;
        this.title = title;
        this.instructor = instructor;
    }

    public String getCourseId() {
        return courseId;
    }

    public String getTitle() {
        return title;
    }

    public String getInstructor() {
        return instructor;
    }
}
