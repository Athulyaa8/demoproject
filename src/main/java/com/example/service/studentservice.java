package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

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
        log.info("Fetching all students from database");
        List<Student> students = studentRepository.findAll();
        log.debug("Total students fetched: {}", students.size());
        return students;
    }

    public Optional<Student> getStudentById(Long id) {
        log.info("Fetching student with ID: {}", id);
        Optional<Student> student = studentRepository.findById(id);

        if (student.isPresent()) {
            log.debug("Student found: {}", student.get());
        } else {
            log.warn("No student found with ID: {}", id);
        }

        return student;
    }

    public Student saveStudent(Student student) {
        log.info("Saving student: {}", student);
        Student savedStudent = studentRepository.save(student);
        log.debug("Student saved successfully with ID: {}", savedStudent.getId());
        return savedStudent;
    }

    public Student createStudent(Student studentRequest) {
        log.info("Creating new student record for name: {}", studentRequest.getName());
        Student student = Student.builder()
                .name(studentRequest.getName())
                .email(studentRequest.getEmail())
                .course(studentRequest.getCourse())
                .build();

        Student savedStudent = studentRepository.save(student);
        log.info("New student created with ID: {}", savedStudent.getId());
        return savedStudent;
    }

    public void deleteStudent(Long id) {
        log.warn("Deleting student with ID: {}", id);
        try {
            studentRepository.deleteById(id);
            log.info("Student with ID {} deleted successfully", id);
        } catch (Exception e) {
            log.error("Error occurred while deleting student with ID {}: {}", id, e.getMessage(), e);
        }
    }
}

