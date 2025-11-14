package dev.mathalama.model;

import dev.mathalama.observer.CourseObserver;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Course {

    private final String id;
    private final String title;
    private final String description;
    private final Instructor instructor;
    private final int maxStudents;

    private final List<Lesson> lessons = new ArrayList<>();
    private final List<Student> enrolledStudents = new ArrayList<>();
    private final List<CourseObserver> observers = new ArrayList<>();

    private Course(Builder builder) {
        this.id = builder.id;
        this.title = builder.title;
        this.description = builder.description;
        this.instructor = builder.instructor;
        this.maxStudents = builder.maxStudents;
    }

    // Builder
    public static class Builder {
        private String id;
        private String title;
        private String description;
        private Instructor instructor;
        private int maxStudents = 100;

        public Builder id(String id) {
            this.id = id;
            return this;
        }

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder instructor(Instructor instructor) {
            this.instructor = instructor;
            return this;
        }

        public Builder maxStudents(int maxStudents) {
            this.maxStudents = maxStudents;
            return this;
        }

        public Course build() {
            if (id == null || title == null || instructor == null) {
                throw new IllegalStateException("Course must have id, title and instructor");
            }
            return new Course(this);
        }
    }

    // Subject methods (Observer)
    public void addObserver(CourseObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(CourseObserver observer) {
        observers.remove(observer);
    }

    private void notifyLessonAdded(Lesson lesson) {
        for (CourseObserver observer : observers) {
            observer.onLessonAdded(this, lesson);
        }
    }

    private void notifyAnnouncement(String message) {
        for (CourseObserver observer : observers) {
            observer.onAnnouncement(this, message);
        }
    }

    public void enroll(Student student) {
        if (enrolledStudents.size() >= maxStudents) {
            throw new IllegalStateException("Course is full");
        }
        enrolledStudents.add(student);
    }

    public void addLesson(Lesson lesson) {
        lessons.add(lesson);
        notifyLessonAdded(lesson);
    }

    public void announce(String message) {
        notifyAnnouncement(message);
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public List<Lesson> getLessons() {
        return Collections.unmodifiableList(lessons);
    }

    public List<Student> getEnrolledStudents() {
        return Collections.unmodifiableList(enrolledStudents);
    }
}
