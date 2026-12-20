package com.example.bytequiz;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Viktorinadagi bitta savol modeli.
 */
public class Question {

    private final String category;
    private final String topic;
    private final String difficulty;
    private final String text;
    private final List<String> options;
    private final int correctIndex;
    private final String explanation;

    public Question(String category, String topic, String text, String[] options,
                    int correctIndex, String explanation) {
        this(category, topic, "O‘rta", text, options, correctIndex, explanation);
    }

    public Question(String category, String topic, String difficulty, String text,
                    String[] options, int correctIndex, String explanation) {
        if (options == null || options.length != 4) {
            throw new IllegalArgumentException("Har bir savolda 4 ta variant bo‘lishi kerak");
        }
        if (correctIndex < 0 || correctIndex > 3) {
            throw new IllegalArgumentException("To‘g‘ri javob indeksi 0–3 oralig‘ida bo‘lishi kerak");
        }
        this.category = category;
        this.topic = topic;
        this.difficulty = difficulty;
        this.text = text;
        List<String> copy = new ArrayList<>(4);
        Collections.addAll(copy, options);
        this.options = Collections.unmodifiableList(copy);
        this.correctIndex = correctIndex;
        this.explanation = explanation;
    }

    public String getCategory() {
        return category;
    }

    public String getTopic() {
        return topic;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public String getText() {
        return text;
    }

    public String getOption(int index) {
        return options.get(index);
    }

    public List<String> getOptions() {
        return options;
    }

    public int getCorrectIndex() {
        return correctIndex;
    }

    public String getExplanation() {
        return explanation;
    }
}
