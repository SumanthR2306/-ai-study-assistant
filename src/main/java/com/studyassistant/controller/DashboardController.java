package com.studyassistant.controller;

import com.studyassistant.entity.Student;
import com.studyassistant.service.NoteService;
import com.studyassistant.service.ProgressService;
import com.studyassistant.service.QuizService;
import com.studyassistant.service.SuggestionService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final NoteService noteService;
    private final QuizService quizService;
    private final ProgressService progressService;
    private final SuggestionService suggestionService;

    public DashboardController(NoteService noteService, QuizService quizService, ProgressService progressService, SuggestionService suggestionService) {
        this.noteService = noteService;
        this.quizService = quizService;
        this.progressService = progressService;
        this.suggestionService = suggestionService;
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        Student student = (Student) session.getAttribute("student");
        model.addAttribute("student", student);
        model.addAttribute("notesCount", noteService.count(student));
        model.addAttribute("quizCount", quizService.count(student));
        model.addAttribute("progressCount", progressService.count(student));
        model.addAttribute("totalHours", progressService.totalHours(student));
        model.addAttribute("averageScore", progressService.averageScore(student));
        model.addAttribute("suggestions", suggestionService.suggestions(student));
        return "dashboard";
    }
}
