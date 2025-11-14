package dev.mathalama.factory;

import dev.mathalama.model.Lesson;
import dev.mathalama.model.VideoLesson;

public class VideoLessonFactory implements LessonFactory {

    @Override
    public Lesson createLesson(String id, String title, String videoUrl) {
        return new VideoLesson(id, title, videoUrl);
    }
}
