package com.example.Coursework.Service;

import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class ExaminerServiceImpl implements ExaminerService {

    private final QuestionService questionService;

    public ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public Set<String> getRandomQuestions(int numQuestions) {
        if (numQuestions > questionService.getQuestions().size()) {
            throw new IllegalArgumentException("Слишком большой запрос для количества вопросов на экзамене");
        }
        Set<String> randomQuestions = new HashSet<>();
        while (randomQuestions.size() < numQuestions) {
            String question = questionService.getRandomQuestion();
            randomQuestions.add(question);
        }
        return randomQuestions;
    }
}
