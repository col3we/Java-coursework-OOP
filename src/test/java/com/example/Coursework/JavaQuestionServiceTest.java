package com.example.Coursework;

import com.example.Coursework.Service.JavaQuestionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class JavaQuestionServiceTest {

    private JavaQuestionService javaQuestionService;

    @BeforeEach
    void setup() {
        javaQuestionService = new JavaQuestionService();
    }

    @Test
    void addQuestionFalse() {
        javaQuestionService.addQuestion("Q1" , "A1");
        assertFalse(javaQuestionService.getQuestions().contains("Q2"));
    }

    @Test
    void addQuestionTrue() {
        javaQuestionService.addQuestion("Q2", "A2");
        assertTrue(javaQuestionService.getQuestions().contains("Q2"));
    }

    @Test
    void removeQuestionFalse() {
        javaQuestionService.addQuestion("Q3", "A3");
        javaQuestionService.removeQuestion("Q4");
        assertTrue(javaQuestionService.getQuestions().contains("Q3"));
    }

    @Test
    void removeQuestionTrue() {
        javaQuestionService.addQuestion("Q4", "A4");
        javaQuestionService.removeQuestion("Q4");
        assertFalse(javaQuestionService.getQuestions().contains("Q4"));
    }

    @Test
    void getRandomQuestionNotNull() {
        javaQuestionService.addQuestion("Q5", "A5");
        String randomQuestion = javaQuestionService.getRandomQuestion();
        assertNotNull(randomQuestion);
    }

}
