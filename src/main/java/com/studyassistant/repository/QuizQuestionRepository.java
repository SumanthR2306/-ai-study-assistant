package com.studyassistant.repository;

import com.studyassistant.entity.QuizQuestion;
import com.studyassistant.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuizQuestionRepository extends JpaRepository<QuizQuestion, Long> {

    List<QuizQuestion> findTop10ByStudentOrderByCreatedAtDesc(Student student);

    long countByStudent(Student student);
}
