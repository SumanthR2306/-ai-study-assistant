package com.studyassistant.service;

import com.studyassistant.entity.Note;
import com.studyassistant.entity.QuizQuestion;
import com.studyassistant.entity.Student;
import com.studyassistant.repository.QuizQuestionRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class QuizService {

    private final NoteService noteService;
    private final QuizQuestionRepository quizQuestionRepository;

    public QuizService(NoteService noteService, QuizQuestionRepository quizQuestionRepository) {
        this.noteService = noteService;
        this.quizQuestionRepository = quizQuestionRepository;
    }

    public List<QuizQuestion> generate(Student student, String subject) {
        List<Note> notes = noteService.findNotes(student, subject);
        List<QuizQuestion> questions = new ArrayList<>();

        for (Note note : notes.stream().limit(5).toList()) {
            String[] sentences = note.getContent().split("[.!?]");
            String answer = Arrays.stream(sentences)
                    .map(String::trim)
                    .filter(sentence -> sentence.length() > 20)
                    .findFirst()
                    .orElse(note.getContent().length() > 120 ? note.getContent().substring(0, 120) : note.getContent());

            QuizQuestion question = new QuizQuestion();
            question.setStudent(student);
            question.setSubject(note.getSubject());
            question.setQuestion("Explain the key idea from: " + note.getTitle());
            question.setAnswer(answer);
            questions.add(quizQuestionRepository.save(question));
        }

        if (questions.isEmpty()) {
            QuizQuestion fallback = new QuizQuestion();
            fallback.setStudent(student);
            fallback.setSubject(subject == null || subject.isBlank() ? "General" : subject);
            fallback.setQuestion("Add notes for this subject, then generate a richer quiz from your own material.");
            fallback.setAnswer("Create at least one note with detailed content.");
            questions.add(quizQuestionRepository.save(fallback));
        }
        return questions;
    }

    public List<QuizQuestion> recent(Student student) {
        return quizQuestionRepository.findTop10ByStudentOrderByCreatedAtDesc(student);
    }

    public long count(Student student) {
        return quizQuestionRepository.countByStudent(student);
    }
}
