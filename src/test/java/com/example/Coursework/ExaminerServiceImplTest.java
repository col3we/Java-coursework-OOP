package com.example.Coursework;

import com.example.Coursework.Service.ExaminerServiceImpl;
import com.example.Coursework.Service.QuestionService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExaminerServiceImplTest {

    @Mock
    QuestionService questionService;

    @InjectMocks
    ExaminerServiceImpl examinerService;

    @Test
    void getRandomQuestions_returnsRequestedAmount() {
        when(questionService.getQuestions()).thenReturn(Set.of("Q1", "Q2", "Q3"));
        when(questionService.getRandomQuestion())
                .thenReturn("Q1", "Q2", "Q3");

        Set<String> result = examinerService.getRandomQuestions(2);

        assertEquals(2, result.size());
        assertTrue(result.contains("Q1") || result.contains("Q2") || result.contains("Q3"));
    }

    @Test
    void getRandomQuestions_throwsIfTooManyRequested() {
        when(questionService.getQuestions()).thenReturn(Set.of("Q1", "Q2"));

        assertThrows(IllegalArgumentException.class,
                () -> examinerService.getRandomQuestions(3));
    }
}
