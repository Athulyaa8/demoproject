package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.entity.Student;
import com.example.repo.StudentRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class studentservice {
    private final StudentRepository studentRepository;

    public studentservice(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudents() {
        log.info("Fetching all students");
        return studentRepository.findAll();
    }

    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    public Student createStudent(Student studentRequest) {
        Student student = Student.builder()
                .name(studentRequest.getName())
                .email(studentRequest.getEmail())
                .course(studentRequest.getCourse())
                .build();

        return studentRepository.save(student);
    }

    public void deleteStudent(Long id) {
        log.warn("Deleting student with id {}", id);
        studentRepository.deleteById(id);
    }
}
