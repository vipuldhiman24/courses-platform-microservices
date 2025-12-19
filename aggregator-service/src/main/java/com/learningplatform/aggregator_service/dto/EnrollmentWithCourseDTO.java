package com.learningplatform.aggregator_service.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EnrollmentWithCourseDTO {
    private EnrollmentResponseDTO enrollment;
    private CourseResponseDTO course;
}