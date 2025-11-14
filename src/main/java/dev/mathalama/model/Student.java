package dev.mathalama.model;

import dev.mathalama.observer.CourseObserver;

public class Student extends User implements CourseObserver {

    public Student(String id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public void onLessonAdded(Course course, Lesson lesson) {
        System.out.println("[Notification to " + getName() + "] "
                + "New lesson in course '" + course.getTitle()
                + "': " + lesson.getTitle());
    }

    @Override
    public void onAnnouncement(Course course, String message) {
        System.out.println("[Announcement to " + getName() + "] "
                + "Course '" + course.getTitle() + "': " + message);
    }
}
