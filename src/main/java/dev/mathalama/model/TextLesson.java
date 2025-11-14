package dev.mathalama.model;

public class TextLesson implements Lesson {

    private final String id;
    private final String title;
    private final String text;

    public TextLesson(String id, String title, String text) {
        this.id = id;
        this.title = title;
        this.text = text;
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
        return text;
    }

    public String getText() {
        return text;
    }
}
