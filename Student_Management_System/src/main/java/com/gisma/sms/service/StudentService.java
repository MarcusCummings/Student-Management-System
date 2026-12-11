package com.gisma.sms.service;

import com.gisma.sms.model.Student;
import com.gisma.sms.repository.StudentRepository;

import java.util.List;
import java.util.Optional;

public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public void addStudent(Student student) {
        if (repository.findById(student.getId()).isPresent()) {
            throw new IllegalArgumentException("A student with this ID already exists.");
        }
        repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Optional<Student> findStudent(String id) {
        return repository.findById(id);
    }

    public void updateStudent(Student student) {
        if (repository.findById(student.getId()).isEmpty()) {
            throw new IllegalArgumentException("Student does not exist.");
        }
        repository.save(student);
    }

    public boolean deleteStudent(String id) {
        return repository.deleteById(id);
    }
}
