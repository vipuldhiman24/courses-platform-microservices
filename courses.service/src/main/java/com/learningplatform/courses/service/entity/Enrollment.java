package com.learningplatform.courses.service.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;


import java.time.LocalDate;

@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long enrollmentId;


    private Long studentId; // reference to student-service

    private Long courseId; // reference to course master table

    private LocalDate enrollmentDate;


    @Enumerated(EnumType.STRING)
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
