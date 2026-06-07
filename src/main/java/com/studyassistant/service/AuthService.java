package com.studyassistant.service;

import com.studyassistant.entity.Student;
import com.studyassistant.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final StudentRepository studentRepository;

    public AuthService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student register(Student student) {
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new IllegalArgumentException("Email is already registered.");
        }
        return studentRepository.save(student);
    }

    public Optional<Student> login(String email, String password) {
        return studentRepository.findByEmail(email)
                .filter(student -> student.getPassword().equals(password));
    }

    public Student updateProfile(Student currentStudent, Student form) {
        currentStudent.setName(form.getName());
        currentStudent.setMajor(form.getMajor());
        currentStudent.setStudyGoal(form.getStudyGoal());
        if (form.getPassword() != null && !form.getPassword().isBlank()) {
            currentStudent.setPassword(form.getPassword());
        }
        return studentRepository.save(currentStudent);
    }
}
