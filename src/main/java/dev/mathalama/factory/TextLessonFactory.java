package dev.mathalama.factory;

import dev.mathalama.model.Lesson;
import dev.mathalama.model.TextLesson;

public class TextLessonFactory implements LessonFactory {

    @Override
    public Lesson createLesson(String id, String title, String text) {
        return new TextLesson(id, title, text);
    }
}
