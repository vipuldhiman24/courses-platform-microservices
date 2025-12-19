package com.learningplatform.aggregator_service.service;


import com.learningplatform.aggregator_service.client.CourseClient;
import com.learningplatform.aggregator_service.client.StudentClient;
import com.learningplatform.aggregator_service.dto.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j

public class AggregatorService {
    private final StudentClient studentClient;
    private final CourseClient courseClient;



    public StudentSummaryDTO getStudentSummaryByName(String name) {
        StudentResponseDTO student = studentClient.getByName(name);
        if (student == null) return null;

        Long studentId = student.getStudentId();
        if (studentId == null) {
            return StudentSummaryDTO.builder()
                    .student(student)
                    .enrollments(Collections.emptyList())
                    .build();
        }

        List<EnrollmentResponseDTO> enrollments = courseClient.getByStudentId(studentId);
        if (enrollments == null || enrollments.isEmpty()) {
            return StudentSummaryDTO.builder()
                    .student(student)
                    .enrollments(Collections.emptyList())
                    .build();
        }

        List<EnrollmentWithCourseDTO> enriched = enrollments.stream()
                .map(en -> {
                    CourseResponseDTO course = null;
                    try {
                        course = courseClient.getCourseById(en.getCourseId());
                    } catch (Exception ex) {
                        log.warn("Failed to fetch course id={} : {}", en.getCourseId(), ex.getMessage());
                    }
                    return EnrollmentWithCourseDTO.builder()
                            .enrollment(en)
                            .course(course)
                            .build();
                })
                .collect(Collectors.toList());

        return StudentSummaryDTO.builder()
                .student(student)
                .enrollments(enriched)
                .build();
    }
    public StudentSummaryDTO getStudentSummaryById(Long id){

        StudentResponseDTO studentResponseDTO = studentClient.getStudentById(id);
        if(studentResponseDTO==null) return null;


        List<EnrollmentResponseDTO> enrollments = courseClient.getByStudentId(id);



        if(enrollments == null ||  enrollments.isEmpty()){
            return StudentSummaryDTO.builder()
                    .student(studentResponseDTO)
                    .enrollments(Collections.emptyList())
                    .build();
        }
        List<EnrollmentWithCourseDTO> enriched = enrollments.stream()
                .map(en -> {
                    CourseResponseDTO course = null;
                    try{
                        course = courseClient.getCourseById(en.getCourseId());
                    }catch (Exception ex) {
                        log.warn("Failed to fetch course id={} : {}", en.getCourseId(), ex.getMessage());
                    }
                    return EnrollmentWithCourseDTO.builder()
                            .enrollment(en)
                            .course(course)
                            .build();
                })
                .collect(Collectors.toList());


        return StudentSummaryDTO
                .builder()
                .student(studentResponseDTO)
                .enrollments(enriched)
                .build();

    }
}
