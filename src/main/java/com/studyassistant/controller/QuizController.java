package com.studyassistant.controller;

import com.studyassistant.entity.Student;
import com.studyassistant.service.QuizService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    @GetMapping("/quiz")
    public String quiz(HttpSession session, Model model) {
        Student student = (Student) session.getAttribute("student");
        model.addAttribute("questions", quizService.recent(student));
        return "quiz";
    }

    @PostMapping("/quiz/generate")
    public String generate(@RequestParam(required = false) String subject, HttpSession session, Model model) {
        Student student = (Student) session.getAttribute("student");
        model.addAttribute("questions", quizService.generate(student, subject));
        model.addAttribute("subject", subject);
        return "quiz";
    }
}
