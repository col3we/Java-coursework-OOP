package com.example.Coursework.Service;

import java.util.Set;

public interface QuestionService {
    void addQuestion(String question, String answer);
    void removeQuestion(String question);
    Set<String> getQuestions();
    Set<String> getAnswers();
    String getRandomQuestion();
}

