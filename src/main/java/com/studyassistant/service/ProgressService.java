package com.studyassistant.service;

import com.studyassistant.entity.ProgressRecord;
import com.studyassistant.entity.Student;
import com.studyassistant.repository.ProgressRecordRepository;
import org.springframework.stereotype.Service;

import java.util.DoubleSummaryStatistics;
import java.util.List;

@Service
public class ProgressService {

    private final ProgressRecordRepository progressRecordRepository;

    public ProgressService(ProgressRecordRepository progressRecordRepository) {
        this.progressRecordRepository = progressRecordRepository;
    }

    public ProgressRecord save(ProgressRecord record, Student student) {
        record.setStudent(student);
        return progressRecordRepository.save(record);
    }

    public List<ProgressRecord> findAll(Student student) {
        return progressRecordRepository.findByStudentOrderByStudyDateDesc(student);
    }

    public long count(Student student) {
        return progressRecordRepository.countByStudent(student);
    }

    public double totalHours(Student student) {
        return findAll(student).stream().mapToDouble(ProgressRecord::getHoursStudied).sum();
    }

    public double averageScore(Student student) {
        DoubleSummaryStatistics stats = findAll(student).stream()
                .mapToDouble(ProgressRecord::getQuizScore)
                .summaryStatistics();
        return stats.getCount() == 0 ? 0 : stats.getAverage();
    }
}
