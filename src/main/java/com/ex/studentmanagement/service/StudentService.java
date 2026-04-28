package com.ex.studentmanagement.service;

import com.ex.studentmanagement.model.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface StudentService {

    Page<Student> getAll(String keyword, Pageable pageable);
    Student create(Student student);
    Student update(Long id, Student student);
    void delete(Long id);
    Student getById(Long id);
}

