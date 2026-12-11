package com.gisma.sms.repository;

import com.gisma.sms.model.Student;
import java.util.List;
import java.util.Optional;

public interface StudentRepository {
    List<Student> findAll();
    Optional<Student> findById(String id);
    void save(Student student);
    boolean deleteById(String id);
}
