package com.learningplatform.aggregator_service.client;


import com.learningplatform.aggregator_service.dto.CourseResponseDTO;
import com.learningplatform.aggregator_service.dto.EnrollmentResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;


@FeignClient(name = "courses-service", url = "${feign.client.courses.url:}")
public interface CourseClient {
    @GetMapping("/courses/id/{id}")
    CourseResponseDTO getCourseById(@PathVariable("id") Long id);

    @GetMapping("/enrollments/{studentId}")
    List<EnrollmentResponseDTO> getByStudentId(@PathVariable("studentId") Long studentId);
}