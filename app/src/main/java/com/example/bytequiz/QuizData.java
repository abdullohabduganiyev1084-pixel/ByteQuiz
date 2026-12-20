package com.example.bytequiz;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * ByteQuiz savollar bazasi: 200 ta savol (100 ta dasturlash + 100 ta Linux),
 * barchasi o‘zbek tilida, izohlar bilan.
 */
public final class QuizData {

    public static final String CATEGORY_ALL = "Barchasi";
    public static final String CATEGORY_BASICS = "Dasturlash asoslari";
    public static final String CATEGORY_JAVA = "Java";
    public static final String CATEGORY_PYTHON = "Python";
    public static final String CATEGORY_ALGO = "Algoritmlar";
    public static final String CATEGORY_WEB = "Veb dasturlash";
    public static final String CATEGORY_DB = "Ma’lumotlar bazasi";
    public static final String CATEGORY_LINUX_BASICS = "Linux asoslari";
    public static final String CATEGORY_LINUX_ADMIN = "Linux boshqaruv";

    public static final String DIFF_EASY = "Boshlang‘ich";
    public static final String DIFF_MEDIUM = "O‘rta";
    public static final String DIFF_HARD = "Yuqori";

    public static final String[] CATEGORIES = {
            CATEGORY_BASICS, CATEGORY_JAVA, CATEGORY_PYTHON, CATEGORY_ALGO,
            CATEGORY_WEB, CATEGORY_DB, CATEGORY_LINUX_BASICS, CATEGORY_LINUX_ADMIN
    };

    public static final int TOTAL_TARGET = 200;

    private static final List<Question> QUESTIONS = buildQuestions();

    private QuizData() {
    }

    static Question q(String category, String topic, String difficulty, String text,
                      int correctIndex, String explanation, String... options) {
        return new Question(category, topic, difficulty, text, options, correctIndex, explanation);
    }

    private static List<Question> buildQuestions() {
        List<Question> list = new ArrayList<>(TOTAL_TARGET);
        list.addAll(QuizDataProg1.questions());
        list.addAll(QuizDataProg2.questions());
        list.addAll(QuizDataLinux1.questions());
        list.addAll(QuizDataLinux2.questions());
        return Collections.unmodifiableList(list);
    }

    public static List<Question> getAllQuestions() {
        return new ArrayList<>(QUESTIONS);
    }

    public static String[] getCategories() {
        return CATEGORIES.clone();
    }

    public static List<Question> getQuestionsByCategory(String category) {
        if (category == null || CATEGORY_ALL.equals(category)) {
            return getAllQuestions();
        }
        List<Question> filtered = new ArrayList<>();
        for (Question question : QUESTIONS) {
            if (category.equals(question.getCategory())) {
                filtered.add(question);
            }
        }
        return filtered;
    }

    public static int getCountForCategory(String category) {
        if (category == null || CATEGORY_ALL.equals(category)) {
            return QUESTIONS.size();
        }
        int count = 0;
        for (Question question : QUESTIONS) {
            if (category.equals(question.getCategory())) {
                count++;
            }
        }
        return count;
    }

    public static int getTotalCount() {
        return QUESTIONS.size();
    }

    public static Question findByText(String text) {
        if (text == null) {
            return null;
        }
        for (Question question : QUESTIONS) {
            if (text.equals(question.getText())) {
                return question;
            }
        }
        return null;
    }
}
