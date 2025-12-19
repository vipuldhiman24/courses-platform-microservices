package com.learningplatform.courses.service.dto;


import com.learningplatform.courses.service.entity.EnrollmentStatus;
import com.learningplatform.courses.service.entity.Level;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class CourseResponseDTO {

    private Long cousrseID;

    private String courseName;

    private String category; // e.g., Language, STEM, Coding

    private String description;

    private Level level; // Beginner, Intermediate, Advanced

    private Integer durationHours;

    private Boolean active; // true/false
}
