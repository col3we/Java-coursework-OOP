package com.example.Coursework.Controller;

import com.example.Coursework.Service.ExaminerService;
import com.example.Coursework.Service.ExaminerServiceImpl;
import com.example.Coursework.Service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RestController
@RequestMapping("/exam/get")
public class ExamController {

    private final ExaminerServiceImpl examinerService;

    public ExamController(ExaminerServiceImpl examinerService) {
        this.examinerService = examinerService;
    }

    @GetMapping
    public Set<String> getQuestions(@RequestParam("amount") int amount) {
        return examinerService.getRandomQuestions(amount);
    }
}

