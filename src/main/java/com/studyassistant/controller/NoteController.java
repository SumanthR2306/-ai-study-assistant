package com.studyassistant.controller;

import com.studyassistant.entity.Note;
import com.studyassistant.entity.Student;
import com.studyassistant.service.NoteService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class NoteController {

    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    @GetMapping("/notes")
    public String notes(@RequestParam(required = false) String subject, HttpSession session, Model model) {
        Student student = (Student) session.getAttribute("student");
        model.addAttribute("note", new Note());
        model.addAttribute("notes", noteService.findNotes(student, subject));
        model.addAttribute("subject", subject);
        return "notes";
    }

    @PostMapping("/notes")
    public String save(@Valid @ModelAttribute Note note, BindingResult bindingResult, HttpSession session, Model model) {
        Student student = (Student) session.getAttribute("student");
        if (bindingResult.hasErrors()) {
            model.addAttribute("notes", noteService.findNotes(student, null));
            return "notes";
        }
        noteService.save(note, student);
        return "redirect:/notes";
    }

    @PostMapping("/notes/{id}/delete")
    public String delete(@PathVariable Long id, HttpSession session) {
        Student student = (Student) session.getAttribute("student");
        noteService.delete(id, student);
        return "redirect:/notes";
    }
}
