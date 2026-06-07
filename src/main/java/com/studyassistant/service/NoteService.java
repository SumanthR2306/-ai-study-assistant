package com.studyassistant.service;

import com.studyassistant.entity.Note;
import com.studyassistant.entity.Student;
import com.studyassistant.repository.NoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {

    private final NoteRepository noteRepository;

    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    public List<Note> findNotes(Student student, String subject) {
        if (subject == null || subject.isBlank()) {
            return noteRepository.findByStudentOrderByUpdatedAtDesc(student);
        }
        return noteRepository.findByStudentAndSubjectContainingIgnoreCaseOrderByUpdatedAtDesc(student, subject);
    }

    public Note save(Note note, Student student) {
        note.setStudent(student);
        return noteRepository.save(note);
    }

    public void delete(Long id, Student student) {
        noteRepository.findById(id)
                .filter(note -> note.getStudent().getId().equals(student.getId()))
                .ifPresent(noteRepository::delete);
    }

    public long count(Student student) {
        return noteRepository.countByStudent(student);
    }
}
