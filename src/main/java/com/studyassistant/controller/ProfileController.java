package com.studyassistant.controller;

import com.studyassistant.entity.Student;
import com.studyassistant.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ProfileController {

    private final AuthService authService;

    public ProfileController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {
        model.addAttribute("student", session.getAttribute("student"));
        return "profile";
    }

    @PostMapping("/profile")
    public String save(@ModelAttribute Student form, BindingResult bindingResult, HttpSession session, Model model) {
        Student student = (Student) session.getAttribute("student");
        if (bindingResult.hasErrors()) {
            model.addAttribute("student", student);
            return "profile";
        }
        Student saved = authService.updateProfile(student, form);
        session.setAttribute("student", saved);
        return "redirect:/profile?saved";
    }
}
