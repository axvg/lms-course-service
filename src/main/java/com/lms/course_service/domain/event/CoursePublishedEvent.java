package com.lms.course_service.domain.event;

public class CoursePublishedEvent extends DomainEvent {
    private final String courseId;
    private final String title;
    private final double price;

    public CoursePublishedEvent(String courseId, String title, double price) {
        super("CoursePublishedEvent");
        this.courseId = courseId;
        this.title = title;
        this.price = price;
    }

    public String getCourseId() {
        return courseId;
    }

    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }
}
