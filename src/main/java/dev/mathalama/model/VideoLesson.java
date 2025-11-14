package dev.mathalama.model;

public class VideoLesson implements Lesson {

    private final String id;
    private final String title;
    private final String videoUrl;

    public VideoLesson(String id, String title, String videoUrl) {
        this.id = id;
        this.title = title;
        this.videoUrl = videoUrl;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public String getContentSummary() {
        return "Video: " + videoUrl;
    }

    public String getVideoUrl() {
        return videoUrl;
    }
}
