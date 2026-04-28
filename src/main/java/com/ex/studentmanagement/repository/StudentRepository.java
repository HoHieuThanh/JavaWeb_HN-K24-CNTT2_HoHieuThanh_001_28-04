package com.ex.studentmanagement.repository;

import com.ex.studentmanagement.model.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByStudentCode(String studentCode);
    @Query("""
        SELECT s FROM Student s
        WHERE LOWER(s.fullName) LIKE LOWER(CONCAT('%', :keyword, '%'))
           OR LOWER(s.studentCode) LIKE LOWER(CONCAT('%', :keyword, '%'))
    """)
    Page<Student> search(@Param("keyword") String keyword, Pageable pageable);
}

