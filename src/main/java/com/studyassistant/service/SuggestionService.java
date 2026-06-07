package com.studyassistant.service;

import com.studyassistant.entity.Note;
import com.studyassistant.entity.ProgressRecord;
import com.studyassistant.entity.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class SuggestionService {

    private final NoteService noteService;
    private final ProgressService progressService;

    public SuggestionService(NoteService noteService, ProgressService progressService) {
        this.noteService = noteService;
        this.progressService = progressService;
    }

    public List<String> suggestions(Student student) {
        List<String> suggestions = new ArrayList<>();
        List<Note> notes = noteService.findNotes(student, null);
        List<ProgressRecord> progress = progressService.findAll(student);

        if (notes.isEmpty()) {
            suggestions.add("Start by creating one concise note for each active subject.");
        } else {
            Map<String, Long> subjects = notes.stream()
                    .collect(Collectors.groupingBy(Note::getSubject, Collectors.counting()));
            subjects.entrySet().stream()
                    .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                    .limit(3)
                    .forEach(entry -> suggestions.add("Review " + entry.getKey() + " with active recall. You have " + entry.getValue() + " note(s) ready."));
        }

        progress.stream()
                .filter(record -> record.getQuizScore() < 60)
                .findFirst()
                .ifPresent(record -> suggestions.add("Spend a focused 30 minutes on " + record.getSubject() + " because the last quiz score was below 60."));

        if (student.getStudyGoal() != null && !student.getStudyGoal().isBlank()) {
            suggestions.add("Align today's study session with your goal: " + student.getStudyGoal());
        }

        if (suggestions.size() < 3) {
            suggestions.add("Generate a quiz after every study session to turn notes into recall practice.");
        }
        return suggestions;
    }
}
