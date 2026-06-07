package com.studyassistant.controller;

import com.studyassistant.entity.ProgressRecord;
import com.studyassistant.entity.Student;
import com.studyassistant.service.ProgressService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ProgressController {

    private final ProgressService progressService;

    public ProgressController(ProgressService progressService) {
        this.progressService = progressService;
    }

    @GetMapping("/progress")
    public String progress(HttpSession session, Model model) {
        Student student = (Student) session.getAttribute("student");
        model.addAttribute("record", new ProgressRecord());
        model.addAttribute("records", progressService.findAll(student));
        model.addAttribute("totalHours", progressService.totalHours(student));
        model.addAttribute("averageScore", progressService.averageScore(student));
        return "progress";
    }

    @PostMapping("/progress")
    public String save(@Valid @ModelAttribute("record") ProgressRecord record, BindingResult bindingResult, HttpSession session, Model model) {
        Student student = (Student) session.getAttribute("student");
        if (bindingResult.hasErrors()) {
            model.addAttribute("records", progressService.findAll(student));
            return "progress";
        }
        progressService.save(record, student);
        return "redirect:/progress";
    }
}
