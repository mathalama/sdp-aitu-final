package dev.mathalama.factory;

import dev.mathalama.model.Lesson;

public interface LessonFactory {
    Lesson createLesson(String id, String title, String payload);
}
