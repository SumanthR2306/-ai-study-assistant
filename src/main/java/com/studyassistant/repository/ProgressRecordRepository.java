package com.studyassistant.repository;

import com.studyassistant.entity.ProgressRecord;
import com.studyassistant.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProgressRecordRepository extends JpaRepository<ProgressRecord, Long> {

    List<ProgressRecord> findByStudentOrderByStudyDateDesc(Student student);

    long countByStudent(Student student);
}
