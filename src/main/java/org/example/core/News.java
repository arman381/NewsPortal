package org.example.core;

public class News {
    private final String title;
    private final String content;
    private final String category;

    public News(String title, String content, String category) {
        this.title = title;
        this.content = content;
        this.category = category;
    }

    public String getTitle() { return title; }
    public String getContent() { return content; }
    public String getCategory() { return category; }
}
