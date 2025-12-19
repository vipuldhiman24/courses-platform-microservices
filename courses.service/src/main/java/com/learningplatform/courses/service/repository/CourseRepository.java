package com.learningplatform.courses.service.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.learningplatform.courses.service.entity.Course;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course,Long> {

    Optional<Course> findByCourseNameIgnoreCase(String courseName);
}
