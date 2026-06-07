package com.studyassistant.repository;

import com.studyassistant.entity.Note;
import com.studyassistant.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NoteRepository extends JpaRepository<Note, Long> {

    List<Note> findByStudentOrderByUpdatedAtDesc(Student student);

    List<Note> findByStudentAndSubjectContainingIgnoreCaseOrderByUpdatedAtDesc(Student student, String subject);

    long countByStudent(Student student);
}
