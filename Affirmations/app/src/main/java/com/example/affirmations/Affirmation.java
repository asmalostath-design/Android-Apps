package com.example.affirmations;

public class Affirmation {
    private final String text;
    private final int imageResId;

    public Affirmation(String text, int imageResId) {
        this.text = text;
        this.imageResId = imageResId;
    }

    public String getText() {
        return text;
    }

    public int getImageResId() {
        return imageResId;
    }
}