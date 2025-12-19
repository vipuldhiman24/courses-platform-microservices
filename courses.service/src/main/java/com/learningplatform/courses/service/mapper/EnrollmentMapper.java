package com.learningplatform.courses.service.mapper;

import com.learningplatform.courses.service.dto.EnrollmentResponseDTO;
import com.learningplatform.courses.service.entity.Enrollment;

public class EnrollmentMapper {

    public static EnrollmentResponseDTO toDTO(Enrollment enrollment) {

        if (enrollment == null) return null;

        return EnrollmentResponseDTO.builder()
                .studentId(enrollment.getStudentId())
                .courseId(enrollment.getCourseId())
                .enrollmentDate(enrollment.getEnrollmentDate())
                .enrollmentStatus(enrollment.getEnrollmentStatus())
                .progressPercentage(enrollment.getProgressPercentage())
                .assessmentScore1(enrollment.getAssessmentScore1())
                .assessmentScore2(enrollment.getAssessmentScore2())
                .practicalScore1(enrollment.getPracticalScore1())
                .practicalScore2(enrollment.getPracticalScore2())
                .finalExamScore(enrollment.getFinalExamScore())
                .vivaScore(enrollment.getVivaScore())
                .lastAccessDate(enrollment.getLastAccessDate())
                .totalSessionsAttended(enrollment.getTotalSessionsAttended())
                .totalSessionsAvailable(enrollment.getTotalSessionsAvailable())
                .build();
    }

    public static Enrollment toEntity(EnrollmentResponseDTO dto) {

        if (dto == null) return null;

        return Enrollment.builder()
                .studentId(dto.getStudentId())
                .courseId(dto.getCourseId())
                .enrollmentDate(dto.getEnrollmentDate())
                .enrollmentStatus(dto.getEnrollmentStatus())
                .progressPercentage(dto.getProgressPercentage())
                .assessmentScore1(dto.getAssessmentScore1())
                .assessmentScore2(dto.getAssessmentScore2())
                .practicalScore1(dto.getPracticalScore1())
                .practicalScore2(dto.getPracticalScore2())
                .finalExamScore(dto.getFinalExamScore())
                .vivaScore(dto.getVivaScore())
                .lastAccessDate(dto.getLastAccessDate())
                .totalSessionsAttended(dto.getTotalSessionsAttended())
                .totalSessionsAvailable(dto.getTotalSessionsAvailable())
                .build();
    }
}
