package com.learningplatform.aggregator_service.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class StudentSummaryDTO {
    private StudentResponseDTO student;
    private List<EnrollmentWithCourseDTO> enrollments;
}