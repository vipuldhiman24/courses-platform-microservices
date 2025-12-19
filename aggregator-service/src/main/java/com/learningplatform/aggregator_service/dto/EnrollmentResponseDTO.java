package com.learningplatform.aggregator_service.dto;





import lombok.Data;

import java.time.LocalDate;

@Data
public class EnrollmentResponseDTO {
    private Long studentId;
    private Long courseId;
    private LocalDate enrollmentDate;
    private String enrollmentStatus;
    private Integer progressPercentage;
    private Integer assessmentScore1;
    private Integer assessmentScore2;
    private Integer practicalScore1;
    private Integer practicalScore2;
    private Integer finalExamScore;
    private Integer vivaScore;
    private LocalDate lastAccessDate;
    private Integer totalSessionsAttended;
    private Integer totalSessionsAvailable;
}