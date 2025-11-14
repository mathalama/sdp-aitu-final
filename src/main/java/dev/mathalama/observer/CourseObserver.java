package dev.mathalama.observer;

import dev.mathalama.model.Course;
import dev.mathalama.model.Lesson;

public interface CourseObserver {
    void onLessonAdded(Course course, Lesson lesson);
    void onAnnouncement(Course course, String message);
}
