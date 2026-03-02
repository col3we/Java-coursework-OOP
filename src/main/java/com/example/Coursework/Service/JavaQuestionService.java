package com.example.Coursework.Service;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class JavaQuestionService implements QuestionService {

    private final Set<String> questions = new HashSet<>();
    private final Random rand = new Random();
    private int nextId = 1;

    public JavaQuestionService() {
    }

    @Override
    public void addQuestion(String question, String answer) {
        questions.add(question);
        nextId++;
    }

    @Override
    public void removeQuestion(String question) {
        questions.remove(question);
        nextId--;
    }

    @Override
    public Set<String> getQuestions() {
        return questions;
    }

    @Override
    public Set<String> getAnswers() {
        return Set.of();
    }

    @Override
    public String getRandomQuestion() {
        return new ArrayList<>(questions).get(rand.nextInt(questions.size()));
    }
}
