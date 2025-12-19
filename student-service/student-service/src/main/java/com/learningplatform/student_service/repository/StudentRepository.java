package com.learningplatform.student_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.learningplatform.student_service.entity.Student;


import java.util.Optional;


@Repository
public interface StudentRepository extends JpaRepository <Student, Long> {

    Optional<Student> findByEmail(String email);

    Optional<Student> findByNameIgnoreCase(String name); // only if you treat name as unique


}
