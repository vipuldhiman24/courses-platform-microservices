package com.learningplatform.aggregator_service.dto;

import lombok.Data;

@Data
public class StudentResponseDTO {
    private Long studentId;
    private String name;
    private String email;
    private String phoneNumber;
    private String gender; // "MALE"/"FEMALE"
    private Integer age;
}