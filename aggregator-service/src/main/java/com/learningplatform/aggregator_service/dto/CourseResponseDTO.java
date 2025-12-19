package com.learningplatform.aggregator_service.dto;

import lombok.Data;

@Data
public class CourseResponseDTO {
    private Long cousrseID;
    private String courseName;
    private String category;
    private String description;
    private String level;
    private Integer durationHours;
    private Boolean active;
}