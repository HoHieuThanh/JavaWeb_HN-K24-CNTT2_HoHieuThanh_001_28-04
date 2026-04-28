package com.ex.studentmanagement.service;

import com.ex.studentmanagement.model.entity.Student;
import com.ex.studentmanagement.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    @Override
    public Page<Student> getAll(String keyword, Pageable pageable) {
        if (keyword == null || keyword.isBlank()) {
            return repository.findAll(pageable);
        }
        return repository.search(keyword, pageable);
    }

    @Override
    public Student create(Student student) {
        validateDuplicate(null, student);
        return repository.save(student);
    }

    @Override
    public Student update(Long id, Student request) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sinh viên không tồn tại"));
        validateDuplicate(id, request);
        student.setStudentCode(request.getStudentCode());
        student.setFullName(request.getFullName());
        student.setEmail(request.getEmail());
        student.setMajor(request.getMajor());
        student.setGpa(request.getGpa());
        return repository.save(student);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Sinh viên không tồn tại");
        }
        repository.deleteById(id);
    }

    @Override
    public Student getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sinh viên không tồn tại"));
    }

    private void validateDuplicate(Long id, Student req) {
        repository.findByStudentCode(req.getStudentCode())
                .ifPresent(s -> {
                    if (id == null || !s.getId().equals(id)) {
                        throw new RuntimeException("Mã SV đã tồn tại");
                    }
                });
        repository.findAll().forEach(s -> {
            if (s.getEmail().equalsIgnoreCase(req.getEmail())) {
                if (id == null || !s.getId().equals(id)) {
                    throw new RuntimeException("Email đã tồn tại");
                }
            }
        });
    }
}

