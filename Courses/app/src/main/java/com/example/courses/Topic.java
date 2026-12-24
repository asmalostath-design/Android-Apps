package com.example.courses;

public class Topic {
    private final String name;
    private final int count;
    private final int imageResId;

    public Topic(String name, int count, int imageResId) {
        this.name = name;
        this.count = count;
        this.imageResId = imageResId;
    }

    public String getName() {
        return name;
    }

    public int getCount() {
        return count;
    }

    public int getImageResId() {
        return imageResId;
    }
}