package com.learningplatform.courses.service.dto;


import com.learningplatform.courses.service.entity.EnrollmentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class EnrollmentResponseDTO {


    private Long studentId; // reference to student-service

    private Long courseId; // reference to course master table

    private LocalDate enrollmentDate;

    private EnrollmentStatus enrollmentStatus; // ONLINE / OFFLINE / COMPLETED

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
