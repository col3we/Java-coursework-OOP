package com.example.Coursework.Controller;


import com.example.Coursework.Service.JavaQuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/exam/java")
public class JavaQuestionController {

    @Autowired
    private JavaQuestionService javaQuestionService;

    @GetMapping
    public String seeQuestions() {
        return "<p>" + javaQuestionService.getRandomQuestion() + "</p>";
    }

    @GetMapping("/add")
    public String addQuestion(@RequestParam("question") String question, @RequestParam("answer") String answer) {
        javaQuestionService.addQuestion(question, answer);
        return "<p>" + "У Денчика появился новый вопрос на экзамене" + "</p>";
    }

    @GetMapping("/remove")
    public String removeQuestion(@RequestParam("question") String question) {
        javaQuestionService.removeQuestion(question);
        return "<p>У Денчика нет мнения по этому вопросу</p>";
    }
}
